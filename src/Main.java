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
            System.out.println("3. Exit");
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
                    running = false;
                    System.out.println("Exit!");
                    break;
                }

                default: {
                    System.out.println("Invalid.");
                }
                
            }

        }

        scanner.close();

    }
}
