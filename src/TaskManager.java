import java.util.ArrayList;

public class TaskManager {

    private ArrayList<Task> tasks = new ArrayList<>();
    private int nextId;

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
}