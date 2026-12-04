import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        TaskManager taskManager = new TaskManager();

        boolean running = true;

        while(running) {
            System.out.println("\n===== TASK TRACKER =====");
            System.out.println("1. Add Task");
            System.out.println("2. View All Tasks");
            System.out.println("3. Mark task as Completed");
            System.out.println("4. Delete Task");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice) {
                case 1: {
                    System.out.print("Enter task description: ");
                    String desc = scanner.nextLine();

                    Task task = taskManager.addTask(desc);
                    System.out.println("Task added! ID: " + task.getId());
                    break;
                }

                case 2: {
                    taskManager.displayTasks();
                    break;
                }

                case 3: {
                    System.out.print("Enter task ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    if(taskManager.markTaskCompleted(id)) {
                        System.out.println("Task marked as completed.");
                    }
                    else {
                        System.out.println("Invalid task ID.");
                    }
                    break;
                }

                case 4: {
                    System.out.print("Enter Task ID to delete: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    if(taskManager.deleteTask(id)) {
                        System.out.println("Task Deleted");
                    }
                    else {
                        System.out.println("Invalid Task ID");
                    }
                }

                case 5: {
                    running = false;
                    System.out.println("Exit!");
                    break;
                }

                default: {
                    System.out.println("Invalid Option.");
                }

            }

        }

        scanner.close();

    }
}
