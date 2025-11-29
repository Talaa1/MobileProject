package com.example.tripprpject;

import android.os.Bundle;
import android.widget.SearchView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ViewTasksActivity extends AppCompatActivity {

    RecyclerView rv;
    TaskAdapter adapter;
    XMLManager xmlManager;
    SearchView searchView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.view_tasks);

        rv = findViewById(R.id.rvTasks);
        searchView = findViewById(R.id.searchView);
        xmlManager = new XMLManager(this);

        List<Task> list = xmlManager.loadTasks();

        adapter = new TaskAdapter(this, list);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(adapter);

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                adapter.filter(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                adapter.filter(newText);
                return false;
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        List<Task> list = xmlManager.loadTasks();
        adapter.originalList.clear();
        adapter.originalList.addAll(list);

        adapter.filter("");
    }
}
