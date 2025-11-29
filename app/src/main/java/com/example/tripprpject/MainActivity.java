package com.example.tripprpject;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnAdd, btnView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        getSharedPreferences("tasks_xml_storage", MODE_PRIVATE)
                .edit()
                .clear()
                .apply();

        btnAdd = findViewById(R.id.btnAdd);
        btnView = findViewById(R.id.btnView);

        btnAdd.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, AddTaskActivity.class);
            startActivity(i);
        });

        btnView.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, ViewTasksActivity.class);
            startActivity(i);
        });

    }
}
