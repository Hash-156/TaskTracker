import java.util.ArrayList;
import java.io.Serializable;

public class TaskManager implements Serializable {

    private final ArrayList<Task> tasks = new ArrayList<>();
    private int nextId;

    public void displayTasks() {
        if(tasks.isEmpty()) {
            displayTasksByStatus(null);

        }

        for(Task task : tasks) {
            System.out.println("--------------------");
            System.out.println("ID: "+task.getId());
            System.out.println("Description: "+ task.getDesc());
            System.out.println("Status: "+ task.getStatus());
        }
        System.out.println("--------------------");
    }

    public TaskManager() {
        nextId = 1;
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    public Task addTask(String desc) {
        Task task = new Task(desc, nextId++);
        tasks.add(task);
        return task;
    }

    public ArrayList<Task> getAllTasks() {
        return tasks;
    }

    public boolean markTaskCompleted(int id) {
        for(Task task : tasks) {
            if(task.getId() == id) {
                task.setStatus(Status.COMPLETED);
                return true;
            }
        }

        return false;
    }

    public boolean deleteTask(int id) {
        for(Task task : tasks) {
            if(task.getId() == id) {
                tasks.remove(task);
                return true;
            }
        }
        return false;
    }

    public void displayTasksByStatus(Status status) {
        int total = 0;
        int pending = 0;
        int completed = 0;

        System.out.println("\n================ TASK LIST ================\n");
        System.out.printf("%-6s %-30s %-12s%n", "ID", "DESCRIPTION", "STATUS");
        System.out.println("------------------------------------------------");

        for(Task task : tasks) {
            if(task.getStatus() == Status.PENDING) {
                pending++;
            }
            else if(task.getStatus() == Status.COMPLETED) {
                completed++;
            }
            if (status == null || task.getStatus() == status) {

                System.out.printf("%-6d %-30s %-12s%n",
                        task.getId(),
                        task.getDesc(),
                        task.getStatus());

                total++;
            }
        }

        if (total == 0) {
            System.out.println("No tasks found.");
        }

        System.out.println("\nTotal Tasks: " + total);

        if (status == null) {
            System.out.println("Pending: " + pending);
            System.out.println("Completed: " + completed);
        }

        System.out.println("============================================");
    }

    public boolean updateTaskDescription(int id, String newDesc) {

        for(Task task : tasks) {
            if(task.getId() == id) {
                task.setDesc(newDesc);
                return true;
            }
        }
        return false;
    }
}