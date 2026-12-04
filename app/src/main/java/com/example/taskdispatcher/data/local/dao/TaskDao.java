package com.example.taskdispatcher.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import com.example.taskdispatcher.data.local.entity.TaskEntity;
import java.util.List;

@Dao
public interface TaskDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(TaskEntity task);

    @Update
    void update(TaskEntity task);

    @Delete
    void delete(TaskEntity task);

    @Query("SELECT * FROM tasks ORDER BY created_at DESC")
    LiveData<List<TaskEntity>> getAllTasksLive();

    @Query("SELECT * FROM tasks WHERE status = :status ORDER BY created_at DESC")
    LiveData<List<TaskEntity>> getTasksByStatusLive(String status);

    @Query("UPDATE tasks SET status = :newStatus WHERE id = :taskId")
    void updateStatus(int taskId, String newStatus);
}