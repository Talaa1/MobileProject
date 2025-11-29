package com.example.tripprpject;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;
import java.util.List;

public class EditTaskActivity extends AppCompatActivity {

    EditText etFrom, etTo, etNotes;
    Button btnPickDate, btnUpdate, btnDelete;
    TextView tvDate;
    RadioGroup rgType;
    CheckBox cbBreakfast, cbLunch, cbDinner;

    XMLManager xmlManager;

    Task currentTask;
    long taskId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.edit_task);

        etFrom = findViewById(R.id.etFrom);
        etTo = findViewById(R.id.etTo);

        btnPickDate = findViewById(R.id.btnPickDate);
        tvDate = findViewById(R.id.tvDate);

        rgType = findViewById(R.id.rgType);

        cbBreakfast = findViewById(R.id.cbBreakfast);
        cbLunch = findViewById(R.id.cbLunch);
        cbDinner = findViewById(R.id.cbDinner);

        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        xmlManager = new XMLManager(this);

        taskId = getIntent().getLongExtra("taskId", -1);

        if (taskId == -1) {
            Toast.makeText(this, "Error loading task", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        List<Task> list = xmlManager.loadTasks();

        for (Task t : list) {
            if (t.getId() == taskId) {
                currentTask = t;
                break;
            }
        }

        if (currentTask == null) {
            Toast.makeText(this, "Task not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        etFrom.setText(currentTask.getFrom());
        etTo.setText(currentTask.getTo());
        tvDate.setText(currentTask.getDate());

        if (currentTask.getActivityType().equals("Normal"))
            rgType.check(R.id.rbNormal);
        else if (currentTask.getActivityType().equals("Dangerous"))
            rgType.check(R.id.rbDanger);
        else
            rgType.check(R.id.rbBeach);

        cbBreakfast.setChecked(currentTask.isBreakfast());
        cbLunch.setChecked(currentTask.isLunch());
        cbDinner.setChecked(currentTask.isDinner());

        btnPickDate.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new DatePickerDialog(
                    this,
                    (DatePicker view, int year, int month, int day) -> {
                        String date = String.format("%04d-%02d-%02d", year, month + 1, day);
                        tvDate.setText(date);
                    },
                    c.get(Calendar.YEAR),
                    c.get(Calendar.MONTH),
                    c.get(Calendar.DAY_OF_MONTH)
            ).show();
        });

        btnUpdate.setOnClickListener(v -> {
            currentTask.setFrom(etFrom.getText().toString().trim());
            currentTask.setTo(etTo.getText().toString().trim());
            currentTask.setDate(tvDate.getText().toString().trim());

            int id = rgType.getCheckedRadioButtonId();
            if (id > 0) {
                RadioButton rb = findViewById(id);
                currentTask.setActivityType(rb.getText().toString());
            }

            currentTask.setBreakfast(cbBreakfast.isChecked());
            currentTask.setLunch(cbLunch.isChecked());
            currentTask.setDinner(cbDinner.isChecked());

            xmlManager.updateTask(currentTask);

            Toast.makeText(this, "Updated!", Toast.LENGTH_SHORT).show();
            finish();
        });

        btnDelete.setOnClickListener(v -> {
            xmlManager.deleteTask(taskId);
            Toast.makeText(this, "Deleted!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
