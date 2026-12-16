package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskTest {

    @Test
    void testTaskCreation() {
        Task task = new Task(1, "Complete Java Project");

        assertEquals(1, task.getId());
        assertEquals("Complete Java Project", task.getTitle());
        assertEquals("PENDING", task.getStatus());
    }

    @Test
    void testTaskStatusUpdate() {
        Task task = new Task(1, "Complete Java Project");

        task.setStatus("COMPLETED");

        assertEquals("COMPLETED", task.getStatus());
    }

    @Test
    void testCreateTask() {
        TaskManager manager = new TaskManager();

        Task task = manager.createTask("Prepare Assignment");

        assertEquals(1, task.getId());
        assertEquals("Prepare Assignment", task.getTitle());
        assertEquals("PENDING", task.getStatus());
    }

    @Test
    void testViewTasks() {
        TaskManager manager = new TaskManager();

        manager.createTask("Task One");
        manager.createTask("Task Two");

        assertEquals(2, manager.viewTasks().size());
    }

    @Test
    void testEmptyTaskTitle() {
        TaskManager manager = new TaskManager();

        assertThrows(IllegalArgumentException.class,
                () -> manager.createTask(""));
    }
}
