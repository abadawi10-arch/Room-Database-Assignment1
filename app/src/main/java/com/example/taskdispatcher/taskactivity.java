package com.example.taskdispatcher;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;
import com.example.taskdispatcher.data.local.entity.TaskEntity;
import com.example.taskdispatcher.data.local.model.Priority;
import com.example.taskdispatcher.data.repository.TaskRepository;
import com.google.android.material.textfield.TextInputEditText;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Date;

class AddTaskActivity extends AppCompatActivity {

    private TextInputEditText etTitle, etLocation;
    private Spinner spinnerPriority, spinnerStatus;
    private ImageView ivTaskPreview;
    private TaskRepository repository;
    private String savedImagePath = null;

    private final ActivityResultLauncher<String> pickImageLauncher =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    ivTaskPreview.setImageURI(uri);
                    savedImagePath = copyImageToInternalStorage(uri);
                }
            });

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        repository = new TaskRepository(getApplication());

        etTitle = findViewById(R.id.etTaskTitle);
        etLocation = findViewById(R.id.etTaskLocation);
        spinnerPriority = findViewById(R.id.spinnerPriority);
        spinnerStatus = findViewById(R.id.spinnerStatus);
        ivTaskPreview = findViewById(R.id.ivTaskPreview);
        Button btnSelectImage = findViewById(R.id.btnSelectImage);
        Button btnSaveTask = findViewById(R.id.btnSaveTask);

        setupSpinners();

        btnSelectImage.setOnClickListener(v -> pickImageLauncher.launch("image/*"));
        btnSaveTask.setOnClickListener(v -> saveTask());
    }

    private void setupSpinners() {
        ArrayAdapter<Priority> priorityAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                Priority.values()
        );
        spinnerPriority.setAdapter(priorityAdapter);

        String[] statuses = {"Pending", "In Progress", "Completed"};
        ArrayAdapter<String> statusAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                statuses
        );
        spinnerStatus.setAdapter(statusAdapter);
    }

    private void saveTask() {
        String title = etTitle.getText() != null ? etTitle.getText().toString().trim() : "";
        String location = etLocation.getText() != null ? etLocation.getText().toString().trim() : "";

        if (TextUtils.isEmpty(title)) {
            etTitle.setError("Title is required");
            return;
        }
        if (TextUtils.isEmpty(location)) {
            etLocation.setError("Location is required");
            return;
        }

        Priority selectedPriority = (Priority) spinnerPriority.getSelectedItem();
        String selectedStatus = spinnerStatus.getSelectedItem().toString();

        TaskEntity newTask = new TaskEntity(
                title,
                location,
                selectedStatus,
                selectedPriority,
                new Date(),
                savedImagePath
        );

        repository.insert(newTask);
        Toast.makeText(this, "Task saved successfully!", Toast.LENGTH_SHORT).show();
        finish();
    }

    private String copyImageToInternalStorage(Uri uri) {
        try {
            InputStream inputStream = getContentResolver().openInputStream(uri);
            if (inputStream == null) return null;

            File directory = new File(getFilesDir(), "task_images");
            if (!directory.exists()) {
                directory.mkdirs();
            }

            File imageFile = new File(directory, "IMG_" + System.currentTimeMillis() + ".jpg");
            OutputStream outputStream = new FileOutputStream(imageFile);

            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }

            outputStream.close();
            inputStream.close();
            return imageFile.getAbsolutePath();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}