package com.example;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {

    private List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public Task createTask(String title) {

        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Task title cannot be empty");
        }

        Task task = new Task(nextId++, title.trim());
        tasks.add(task);

        return task;
    }

    public List<Task> viewTasks() {
        return new ArrayList<>(tasks);
    }
}
