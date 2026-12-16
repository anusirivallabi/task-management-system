package test.java.com.example;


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
}
