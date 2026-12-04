package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.taskdispatcher.adapter.TaskAdapter;
import com.example.taskdispatcher.data.local.entity.TaskEntity;
import com.example.taskdispatcher.data.local.model.Priority;
import com.example.taskdispatcher.data.repository.TaskRepository;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.Date;

public class MainActivity extends AppCompatActivity {

    private TaskRepository repository;
    private TaskAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        repository = new TaskRepository(getApplication());

        RecyclerView recyclerView = findViewById(R.id.recyclerViewTasks);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new TaskAdapter(new ArrayList<>());
        recyclerView.setAdapter(adapter);


        FloatingActionButton fabAddTask = findViewById(R.id.fabAddTask);
        fabAddTask.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddTaskActivity.class);
            startActivity(intent);
        });

        repository.getAllTasks().observe(this, tasks -> {
            if (tasks != null) {
                if (tasks.isEmpty()) {
                    seedInitialData();
                } else {
                    adapter.setTaskList(tasks);
                }
            }
        });
    }

    private void seedInitialData() {
        repository.insert(new TaskEntity(
                "Critical Core Switch Outage",
                "Central Server Hub",
                "Pending",
                Priority.CRITICAL,
                new Date(),
                null
        ));
        repository.insert(new TaskEntity(
                "Secondary Power Grid Inspection",
                "North Substation",
                "In Progress",
                Priority.HIGH,
                new Date(),
                null
        ));
    }
}