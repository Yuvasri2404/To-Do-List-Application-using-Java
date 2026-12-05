
import java.util.ArrayList;

public class TaskManager {

    private ArrayList<Task> tasks = new ArrayList<>();

    public void addTask(String name) {
        tasks.add(new Task(name));
        System.out.println("Task added successfully!");
    }

    public void viewTasks() {

        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {

            Task task = tasks.get(i);

            String status = task.isCompleted()
                    ? "Completed"
                    : "Pending";

            System.out.println(
                (i + 1) + ". " +
                task.getTaskName() +
                " - " + status
            );
        }
    }

    public void completeTask(int index) {

        if (index >= 1 && index <= tasks.size()) {
            tasks.get(index - 1).markCompleted();
            System.out.println("Task completed!");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    public void deleteTask(int index) {

        if (index >= 1 && index <= tasks.size()) {
            tasks.remove(index - 1);
            System.out.println("Task deleted!");
        } else {
            System.out.println("Invalid task number.");
        }
    }
}
