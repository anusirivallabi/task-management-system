package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskTest {

    @Test
    void testTaskCreation() {
        Task task = new Task(1, "Java Project");
        assertEquals(1, task.getId());
        assertEquals("Java Project", task.getTitle());
        assertEquals("PENDING", task.getStatus());
    }

    @Test
    void testCreateTask() {
        TaskManager manager = new TaskManager();
        Task task = manager.createTask("Complete Assignment");
        assertEquals("Complete Assignment", task.getTitle());
    }

    @Test
    void testViewTasks() {
        TaskManager manager = new TaskManager();
        manager.createTask("Java Project");
        assertEquals(1, manager.viewTasks().size());
    }

    @Test
    void testEmptyTaskTitle() {
        TaskManager manager = new TaskManager();
        assertThrows(IllegalArgumentException.class,
                () -> manager.createTask(""));
    }

    @Test
    void testUpdateTaskStatus() {
        TaskManager manager = new TaskManager();
        manager.addTask(new Task(1, "Java Project"));
        assertTrue(manager.updateTaskStatus(1, "COMPLETED"));
    }

    @Test
    void testDeleteTask() {
        TaskManager manager = new TaskManager();
        manager.addTask(new Task(1, "Documentation"));
        assertTrue(manager.deleteTask(1));
        assertEquals(0, manager.getTasks().size());
    }

    @Test
    void testUpdateNonExistingTask() {
        TaskManager manager = new TaskManager();
        assertFalse(manager.updateTaskStatus(100, "COMPLETED"));
    }

    @Test
    void testDeleteNonExistingTask() {
        TaskManager manager = new TaskManager();
        assertFalse(manager.deleteTask(100));
    }
}