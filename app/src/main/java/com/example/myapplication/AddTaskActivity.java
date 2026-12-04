package com.example.myapplication;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.taskdispatcher.data.local.entity.TaskEntity;
import com.example.taskdispatcher.data.local.model.Priority;
import com.example.taskdispatcher.data.repository.TaskRepository;

import java.util.Date;

public class AddTaskActivity extends AppCompatActivity {

    private EditText etTitle, etLocation;
    private Spinner spinnerStatus, spinnerPriority;
    private TaskRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        repository = new TaskRepository(getApplication());

        etTitle = findViewById(R.id.etTitle);
        etLocation = findViewById(R.id.etLocation);
        spinnerStatus = findViewById(R.id.spinnerStatus);
        spinnerPriority = findViewById(R.id.spinnerPriority);
        Button btnSaveTask = findViewById(R.id.btnSaveTask);

        setupSpinners();

        btnSaveTask.setOnClickListener(v -> saveTask());
    }

    private void setupSpinners() {
        String[] statuses = {"Pending", "In Progress", "Completed"};
        ArrayAdapter<String> statusAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, statuses);
        statusAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStatus.setAdapter(statusAdapter);

        Priority[] priorities = Priority.values();
        ArrayAdapter<Priority> priorityAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, priorities);
        priorityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPriority.setAdapter(priorityAdapter);
    }

    private void saveTask() {
        String title = etTitle.getText().toString().trim();
        String location = etLocation.getText().toString().trim();

        if (title.isEmpty() || location.isEmpty()) {
            Toast.makeText(this, "يرجى ملء جميع الحقول المطلوبة", Toast.LENGTH_SHORT).show();
            return;
        }

        String status = (String) spinnerStatus.getSelectedItem();
        Priority priority = (Priority) spinnerPriority.getSelectedItem();

        TaskEntity newTask = new TaskEntity(title, location, status, priority, new Date(), null);
        repository.insert(newTask);

        Toast.makeText(this, "تم إضافة المهمة بنجاح ✅", Toast.LENGTH_SHORT).show();
        finish();
    }
}