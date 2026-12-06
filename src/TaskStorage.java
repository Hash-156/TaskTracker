
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

public class TaskStorage {

    private static final String FILE_NAME = "tasks.dat";

    public static TaskManager load() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return new TaskManager();
        }

        try (ObjectInputStream input =
                     new ObjectInputStream(new FileInputStream(file))) {

            return (TaskManager) input.readObject();

        } catch (IOException | ClassNotFoundException | ClassCastException e) {

            System.out.println("Could not load saved tasks.");
            System.out.println("Starting with an empty task list.");

            return new TaskManager();
        }
    }

    public static void save(TaskManager taskManager) {

        try (ObjectOutputStream output =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            output.writeObject(taskManager);

        } catch (IOException e) {

            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }
}
