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

public class AddTaskActivity extends AppCompatActivity {

    EditText etFrom, etTo;
    Button btnPickDate, btnSave;
    TextView tvDate;
    RadioGroup rgType;
    CheckBox cbBreakfast, cbLunch, cbDinner;

    XMLManager xmlManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        etFrom = findViewById(R.id.etFrom);
        etTo = findViewById(R.id.etTo);

        btnPickDate = findViewById(R.id.btnPickDate);
        tvDate = findViewById(R.id.tvDate);

        rgType = findViewById(R.id.rgType);

        cbBreakfast = findViewById(R.id.cbBreakfast);
        cbLunch = findViewById(R.id.cbLunch);
        cbDinner = findViewById(R.id.cbDinner);

        btnSave = findViewById(R.id.btnSave);

        xmlManager = new XMLManager(this);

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

        btnSave.setOnClickListener(v -> {

            String from = etFrom.getText().toString().trim();
            String to = etTo.getText().toString().trim();
            String date = tvDate.getText().toString().trim();

            if (from.isEmpty() || to.isEmpty() || date.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            int id = rgType.getCheckedRadioButtonId();
            String activityType = "normal";
            if (id > 0) {
                RadioButton rb = findViewById(id);
                activityType = rb.getText().toString();
            }

            boolean breakfast = cbBreakfast.isChecked();
            boolean lunch = cbLunch.isChecked();
            boolean dinner = cbDinner.isChecked();

            Task t = new Task(
                    from,
                    to,
                    breakfast,
                    lunch,
                    dinner,
                    activityType,
                    date
            );

            List<Task> list = xmlManager.loadTasks();
            list.add(t);
            xmlManager.saveTasks(list);

            Toast.makeText(this, "Task Saved!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
