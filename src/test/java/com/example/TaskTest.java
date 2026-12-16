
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
    void testUpdateTaskStatus() {
        TaskManager manager = new TaskManager();
        Task task = new Task(1, "Java Project");

        manager.addTask(task);

        boolean result = manager.updateTaskStatus(1, "COMPLETED");

        assertTrue(result);
        assertEquals("COMPLETED", task.getStatus());
    }

    @Test
    void testDeleteTask() {
        TaskManager manager = new TaskManager();
        Task task = new Task(2, "Documentation");

        manager.addTask(task);

        boolean result = manager.deleteTask(2);

        assertTrue(result);
        assertEquals(0, manager.getTasks().size());
    }

    @Test
    void testUpdateNonExistingTask() {
        TaskManager manager = new TaskManager();

        boolean result = manager.updateTaskStatus(100, "COMPLETED");

        assertFalse(result);
    }

    @Test
    void testDeleteNonExistingTask() {
        TaskManager manager = new TaskManager();

        boolean result = manager.deleteTask(100);

        assertFalse(result);
    }
}
