package com.example.taskdispatcher.adapter;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication.R;
import com.example.taskdispatcher.data.local.entity.TaskEntity;
import java.io.File;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private List<TaskEntity> taskList;

    public TaskAdapter(List<TaskEntity> taskList) {
        this.taskList = taskList;
    }

    public void setTaskList(List<TaskEntity> taskList) {
        this.taskList = taskList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        TaskEntity task = taskList.get(position);
        holder.tvTitle.setText(task.getTitle());
        holder.tvLocation.setText("Location: " + task.getLocation());
        holder.tvStatusPriority.setText(task.getStatus() + " | " + task.getPriority());

        if (task.getImagePath() != null && !task.getImagePath().isEmpty()) {
            File imgFile = new File(task.getImagePath());
            if (imgFile.exists()) {
                holder.ivImage.setImageURI(Uri.fromFile(imgFile));
            } else {
                holder.ivImage.setImageResource(android.R.drawable.ic_menu_gallery);
            }
        } else {
            holder.ivImage.setImageResource(android.R.drawable.ic_menu_gallery);
        }
    }

    @Override
    public int getItemCount() {
        return taskList == null ? 0 : taskList.size();
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {
        ImageView ivImage;
        TextView tvTitle, tvLocation, tvStatusPriority;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            ivImage = itemView.findViewById(R.id.ivItemImage);
            tvTitle = itemView.findViewById(R.id.tvItemTitle);
            tvLocation = itemView.findViewById(R.id.tvItemLocation);
            tvStatusPriority = itemView.findViewById(R.id.tvItemStatusPriority);
        }
    }
}