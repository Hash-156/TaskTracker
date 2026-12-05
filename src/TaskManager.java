import java.util.ArrayList;

public class TaskManager {

    private ArrayList<Task> tasks = new ArrayList<>();
    private int nextId;

    public void displayTasks() {
        if(tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;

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
        boolean found = false;

        for(Task task : tasks) {
            if(status == null || task.getStatus() == status) {
                System.out.println("ID: "+task.getId()+" | Description "+task.getDesc()+" | Status: "+task.getStatus());
            }
            found = true;
        }

        if(!found){
            System.out.println("No task found.");
        }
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