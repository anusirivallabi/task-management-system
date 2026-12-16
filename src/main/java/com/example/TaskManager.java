package com.example;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    // Person 2: Create task
    public Task createTask(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Task title cannot be empty");
        }

        Task task = new Task(nextId++, title.trim());
        tasks.add(task);
        return task;
    }

    // Person 2: View tasks
    public List<Task> viewTasks() {
        return new ArrayList<>(tasks);
    }

    // Person 3: Add task
    public void addTask(Task task) {
        tasks.add(task);
        nextId = Math.max(nextId, task.getId() + 1);
    }

    // Person 3: Update status
    public boolean updateTaskStatus(int id, String status) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setStatus(status);
                return true;
            }
        }
        return false;
    }

    // Person 3: Delete task
    public boolean deleteTask(int id) {
        return tasks.removeIf(task -> task.getId() == id);
    }

    public List<Task> getTasks() {
        return new ArrayList<>(tasks);
    }
}