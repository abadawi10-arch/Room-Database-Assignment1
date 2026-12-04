package com.example.taskdispatcher.data.repository;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.example.taskdispatcher.data.local.AppDatabase;
import com.example.taskdispatcher.data.local.dao.TaskDao;
import com.example.taskdispatcher.data.local.entity.TaskEntity;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TaskRepository {

    private final TaskDao taskDao;
    private final LiveData<List<TaskEntity>> allTasks;
    private final ExecutorService executorService;

    public TaskRepository(Application application) {
        AppDatabase db = AppDatabase.getInstance(application);
        this.taskDao = db.taskDao();
        this.allTasks = taskDao.getAllTasksLive();
        this.executorService = Executors.newFixedThreadPool(2);
    }

    public LiveData<List<TaskEntity>> getAllTasks() {
        return allTasks;
    }

    public LiveData<List<TaskEntity>> getTasksByStatus(String status) {
        return taskDao.getTasksByStatusLive(status);
    }

    public void insert(TaskEntity task) {
        executorService.execute(() -> taskDao.insert(task));
    }

    public void update(TaskEntity task) {
        executorService.execute(() -> taskDao.update(task));
    }

    public void updateStatus(int taskId, String newStatus) {
        executorService.execute(() -> taskDao.updateStatus(taskId, newStatus));
    }

    public void delete(TaskEntity task) {
        executorService.execute(() -> taskDao.delete(task));
    }
}