import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        TaskManager taskManager = new TaskManager();

        System.out.print("Enter task description: ");
        String desc = scanner.nextLine();

        Task task = taskManager.addTask(desc);

        System.out.println("Task added successfully!");
        System.out.println("Task ID: " + task.getId());

        taskManager.displayTasks();

        scanner.close();

    }
}
