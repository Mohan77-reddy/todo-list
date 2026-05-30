import java.util.ArrayList;
import java.util.Scanner;

public class TodoListApp {
    public static void main(String[] args) {
        ArrayList<String> todoList = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("--- Welcome to Your Java Todo List ---");

        while (running) {
            System.out.println("\nWhat would you like to do?");
            System.out.println("1. View Tasks");
            System.out.println("2. Add Task");
            System.out.println("3. Remove Task");
            System.out.println("4. Exit");
            System.out.print("Choose an option (1-4): ");

            // Read user choice
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume the leftover newline character

            switch (choice) {
                case 1:
                    // View Tasks
                    System.out.println("\n--- Current Tasks ---");
                    if (todoList.isEmpty()) {
                        System.out.println("Your list is empty!");
                    } else {
                        for (int i = 0; i < todoList.size(); i++) {
                            System.out.println((i + 1) + ". " + todoList.get(i));
                        }
                    }
                    break;

                case 2:
                    // Add Task
                    System.out.print("\nEnter the task description: ");
                    String newTask = scanner.nextLine();
                    todoList.add(newTask);
                    System.out.println("Task added successfully!");
                    break;

                case 3:
                    // Remove Task
                    System.out.println("\n--- Remove a Task ---");
                    if (todoList.isEmpty()) {
                        System.out.println("Nothing to remove. Your list is empty!");
                    } else {
                        // Display list first so user knows which number to pick
                        for (int i = 0; i < todoList.size(); i++) {
                            System.out.println((i + 1) + ". " + todoList.get(i));
                        }
                        System.out.print("Enter the number of the task to remove: ");
                        int taskNumber = scanner.nextInt();

                        // Validate input index
                        if (taskNumber > 0 && taskNumber <= todoList.size()) {
                            String removed = todoList.remove(taskNumber - 1);
                            System.out.println("Removed: \"" + removed + "\"");
                        } else {
                            System.out.println("Invalid task number!");
                        }
                    }
                    break;

                case 4:
                    // Exit
                    running = false;
                    System.out.println("\nGoodbye! Have a productive day!");
                    break;

                default:
                    System.out.println("Invalid option. Please enter a number between 1 and 4.");
            }
        }
        
        scanner.close();
    }
}