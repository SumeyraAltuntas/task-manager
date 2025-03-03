package com.example.taskmanager.cli;

import com.example.taskmanager.entity.Task;
import com.example.taskmanager.service.TaskService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class TaskCommandLine implements CommandLineRunner {
    private final TaskService taskService;

    public TaskCommandLine(TaskService taskService) {
        this.taskService = taskService;
    }

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\nTask Manager CLI");
            System.out.println("1. Create Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Mark Task as Completed");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    createTask(scanner);
                    break;
                case 2:
                    viewTasks();
                    break;
                case 3:
                    updateTask(scanner);
                    break;
                case 4:
                    deleteTask(scanner);
                    break;
                case 5:
                    markTaskCompleted(scanner);
                    break;
                case 6:
                    System.out.println("Exiting Task Manager...");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    private void createTask(Scanner scanner) {
        System.out.print("Enter task title: ");
        String title = scanner.nextLine();
        System.out.print("Enter task description: ");
        String description = scanner.nextLine();

        Task task = new Task();
        task.setTitle(title);
        task.setDescription(description);
        task.setCompleted(false);

        taskService.createTask(task);
        System.out.println("Task created successfully!");
    }

    private void viewTasks() {
        List<Task> tasks = taskService.getAllTasks();
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
        } else {
            System.out.println("\nTasks:");
            for (Task task : tasks) {
                System.out.println(task.getId() + ". " + task.getTitle() + " - " + task.getDescription() + " - " + task.getDueDate() + " - " +
                        (task.isCompleted() ? "Completed" : "Pending"));
            }
        }
    }

    private void updateTask(Scanner scanner) {
        System.out.print("Enter task ID to update: ");
        Long id = scanner.nextLong();
        scanner.nextLine();

        System.out.print("Enter new title: ");
        String title = scanner.nextLine();
        System.out.print("Enter new description: ");
        String description = scanner.nextLine();
        System.out.print("Is the task completed? (true/false): ");
        boolean completed = scanner.nextBoolean();

        Task updatedTask = new Task();
        updatedTask.setTitle(title);
        updatedTask.setDescription(description);
        updatedTask.setCompleted(completed);

        try {
            taskService.updateTask(id, updatedTask);
            System.out.println("Task updated successfully!");
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

    private void deleteTask(Scanner scanner) {
        System.out.print("Enter task ID to delete: ");
        Long id = scanner.nextLong();

        try {
            taskService.deleteTask(id);
            System.out.println("Task deleted successfully!");
        } catch (Exception e) {
            System.out.println("Error: Task not found.");
        }
    }

    private void markTaskCompleted(Scanner scanner) {
        System.out.print("Enter task ID to mark as completed: ");
        Long id = scanner.nextLong();

        try {
            taskService.markTaskAsCompleted(id);
            System.out.println("Task marked as completed!");
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }
}