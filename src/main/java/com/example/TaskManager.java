
package com.example;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {

    private List<Task> tasks = new ArrayList<>();

    public void addTask(Task task) {
        tasks.add(task);
    }

    // Person 3: Update task status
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
        return tasks;
    }
}
