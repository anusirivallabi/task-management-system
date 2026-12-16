package com.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        TaskManager manager = new TaskManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nTASK MANAGEMENT SYSTEM");
            System.out.println("1. Create Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Update Task Status");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter task title: ");
                    String title = sc.nextLine();

                    try {
                        Task task = manager.createTask(title);
                        System.out.println("Task created! ID: " + task.getId());
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2:
                    for (Task task : manager.viewTasks()) {
                        System.out.println(task.getId() + " - "
                                + task.getTitle() + " - " + task.getStatus());
                    }
                    break;

                case 3:
                    System.out.print("Enter task ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter status: ");
                    String status = sc.nextLine();

                    System.out.println(manager.updateTaskStatus(updateId, status)
                            ? "Task updated!" : "Task not found.");
                    break;

                case 4:
                    System.out.print("Enter task ID: ");
                    int deleteId = sc.nextInt();

                    System.out.println(manager.deleteTask(deleteId)
                            ? "Task deleted!" : "Task not found.");
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
