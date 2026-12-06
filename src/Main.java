import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        TaskManager taskManager = TaskStorage.load();

        boolean running = true;

        while(running) {
            System.out.println("\n===== TASK TRACKER =====");
            System.out.println("1. Add Task");
            System.out.println("2. View All Tasks");
            System.out.println("3. Mark task as Completed");
            System.out.println("4. Delete Task");
            System.out.println("5. Filter Task by status");
            System.out.println("6. Edit Task description");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch(choice) {
                case "1": {
                    System.out.print("Enter task description: ");
                    String desc = scanner.nextLine().trim();

                    if(desc.isEmpty()) {
                        System.out.println("Task description cannot be empty.");
                    }
                    else{
                        taskManager.addTask(desc);
                        TaskStorage.save(taskManager);
                        System.out.println("Task added successfully.");
                    }
                    break;
                }

                case "2": {
                    taskManager.displayTasks();
                    break;
                }

                case "3": {
                    System.out.print("Enter task ID: ");
                    String id = scanner.nextLine().trim();

                    try{
                        int intid = Integer.parseInt(id);

                        if(taskManager.markTaskCompleted(intid)) {
                            TaskStorage.save(taskManager);
                            System.out.println("Task marked as completed");
                        }
                        else{
                            System.out.println("Task id not found.");
                        }
                    }
                    catch(NumberFormatException e) {
                        System.out.println("Invalid ID.");
                    }
                    break;
                }

                case "4": {
                    System.out.print("Enter Task ID to delete: ");
                    String delId = scanner.nextLine().trim();

                    try{
                        int intdelId = Integer.parseInt(delId);

                        if(taskManager.deleteTask(intdelId)) {
                            TaskStorage.save(taskManager);
                            System.out.println("Task Deleted.");
                        }
                        else{
                            System.out.println("Task id not found.");
                        }
                    }
                    catch(NumberFormatException e) {
                        System.out.println("Invalid ID.");
                    }
                    break;
                }

                case "5": {
                    System.out.println("");
                    System.out.println("1. All Tasks");
                    System.out.println("2. Pending Tasks");
                    System.out.println("3. Completed Tasks");
                    System.out.println("Choose a filter");

                    String filter = scanner.nextLine().trim();

                    switch(filter){
                        case "1":{
                            taskManager.displayTasks();
                            break;
                        }
                        case "2":{
                            taskManager.displayTasksByStatus(Status.PENDING);
                            break;
                        }
                        case "3":{
                            taskManager.displayTasksByStatus(Status.COMPLETED);
                            break;
                        }
                        default:{
                            System.out.println("Invalid choice.");
                        }
                    }
                    break;
                }

                case "6": {
                    System.out.println("Enter task ID: ");
                    String editId = scanner.nextLine().trim();

                    try {
                        int intEditid = Integer.parseInt(editId);

                        System.out.println("Enter new description: ");
                        String newDesc = scanner.nextLine().trim();

                        if(newDesc.isEmpty()) {
                            System.out.println("Description cannot be empty.");
                        }

                        else if (taskManager.updateTaskDescription(intEditid, newDesc)) {
                            TaskStorage.save(taskManager);
                            System.out.println("Task updated successfully.");
                        }
                        else {
                            System.out.println("Task ID not found.");
                        }
                    }
                    catch (NumberFormatException e) {
                        System.out.println("Invalid ID. Please enter a number.");
                    }
                    break;
                }

                case "7": {
                    running = false;
                    System.out.println("Exit!");
                    break;
                }

                default: {
                    System.out.println("Invalid Option. Please select 1-6.");
                }

            }

        }

        scanner.close();

    }
}
