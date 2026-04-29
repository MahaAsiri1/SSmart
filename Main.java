import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TaskManager manager = new TaskManager();
        int choice;

        do {
            System.out.println("\n===== Smart Task Manager =====");
            System.out.println("1. Add Task");
            System.out.println("2. View All Tasks");
            System.out.println("3. Execute Highest Priority Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Undo Last Operation");
            System.out.println("6. Search Task by ID");
            System.out.println("7. Display Size");
            System.out.println("8. Check if Empty");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Task ID: ");
                    int id = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter Task Title: ");
                    String title = input.nextLine();

                    System.out.print("Enter Task Description: ");
                    String description = input.nextLine();

                    System.out.print("Enter Task Priority (1 = highest priority): ");
                    int priority = input.nextInt();

                    manager.addTask(id, title, description, priority);
                    break;

                case 2:
                    manager.viewTasks();
                    break;

                case 3:
                    manager.executeHighestPriorityTask();
                    break;

                case 4:
                    System.out.print("Enter Task ID to delete: ");
                    int deleteId = input.nextInt();
                    manager.deleteTask(deleteId);
                    break;

                case 5:
                    manager.undoLastOperation();
                    break;

                case 6:
                    System.out.print("Enter Task ID to search: ");
                    int searchId = input.nextInt();
                    manager.searchTask(searchId);
                    break;

                case 7:
                    manager.displaySize();
                    break;

                case 8:
                    manager.checkIfEmpty();
                    break;

                case 9:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 9);

        input.close();
    }
}
