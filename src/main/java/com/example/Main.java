package com.example;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        TaskManager manager = new TaskManager();
        Scanner scanner = new Scanner(System.in);

        System.out.println("TASK MANAGEMENT SYSTEM");

        while (true) {

            System.out.println("\n1. Create Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Task Title: ");
                    String title = scanner.nextLine();

                    try {
                        Task task = manager.createTask(title);

                        System.out.println("Task Created Successfully!");
                        System.out.println("Task ID: " + task.getId());
                        System.out.println("Status: " + task.getStatus());

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2:
                    List<Task> tasks = manager.viewTasks();

                    if (tasks.isEmpty()) {
                        System.out.println("No tasks available.");
                    } else {
                        System.out.println("\n------ ALL TASKS ------");

                        for (Task task : tasks) {
                            System.out.println("ID: " + task.getId());
                            System.out.println("Title: " + task.getTitle());
                            System.out.println("Status: " + task.getStatus());
                            System.out.println("----------------------");
                        }
                    }
                    break;

                case 3:
                    System.out.println("Exiting Application...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
