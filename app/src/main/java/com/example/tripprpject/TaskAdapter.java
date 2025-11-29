package com.example.tripprpject;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    Context context;
    List<Task> originalList;
    List<Task> filteredList;

    public TaskAdapter(Context context, List<Task> list) {
        this.context = context;
        this.originalList = list;
        this.filteredList = new ArrayList<>(list);
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.task_item, parent, false);
        return new TaskViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task t = filteredList.get(position);

        holder.tvTitle.setText(t.getFrom() + " → " + t.getTo());
        holder.tvDate.setText("Date: " + t.getDate());
        holder.tvType.setText("Type: " + t.getActivityType());
        holder.tvMeals.setText("Meals: " +
                (t.isBreakfast() ? "Breakfast " : "") +
                (t.isLunch() ? "Lunch " : "") +
                (t.isDinner() ? "Dinner " : "")
        );

        // CLICK → open Edit Task
        holder.itemView.setOnClickListener(v -> {
            Intent i = new Intent(context, EditTaskActivity.class);
            i.putExtra("taskId", t.getId());
            context.startActivity(i);
        });
    }

    @Override
    public int getItemCount() {
        return filteredList.size();
    }


    public void filter(String text) {
        filteredList.clear();

        if (text.isEmpty()) {
            filteredList.addAll(originalList);
        } else {
            text = text.toLowerCase();

            for (Task t : originalList) {
                if (t.getFrom().toLowerCase().contains(text) ||
                        t.getTo().toLowerCase().contains(text) ||
                        t.getActivityType().toLowerCase().contains(text) ||
                        t.getDate().toLowerCase().contains(text)
                ) {
                    filteredList.add(t);
                }
            }
        }

        notifyDataSetChanged();
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDate, tvType, tvMeals;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvType = itemView.findViewById(R.id.tvType);
            tvMeals = itemView.findViewById(R.id.tvMeals);
        }

    }
}
