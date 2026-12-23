import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TaskManager {

    static class Task {
        String title;
        boolean completed;

        Task(String title) {
            this.title = title;
            this.completed = false;
        }

        @Override
        public String toString() {
            return (completed ? "[x] " : "[ ] ") + title;
        }
    }

    private static final List<Task> tasks = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Simple Java Task Manager ===");

        while (running) {
            System.out.println("\n1. Add Task | 2. View Tasks | 3. Complete Task | 4. Exit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter task title: ");
                    String title = scanner.nextLine().trim();
                    if (!title.isEmpty()) {
                        tasks.add(new Task(title));
                        System.out.println("Task added.");
                    }
                    break;

                case "2":
                    listTasks();
                    break;

                case "3":
                    listTasks();
                    if (!tasks.isEmpty()) {
                        System.out.print("Enter task number to mark complete: ");
                        try {
                            int index = Integer.parseInt(scanner.nextLine().trim()) - 1;
                            if (index >= 0 && index < tasks.size()) {
                                tasks.get(index).completed = true;
                                System.out.println("Task marked as completed.");
                            } else {
                                System.out.println("Invalid task number.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Please enter a valid number.");
                        }
                    }
                    break;

                case "4":
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }

    private static void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }
        System.out.println("\nYour Tasks:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }
}

