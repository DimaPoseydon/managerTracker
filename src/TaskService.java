import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TaskService {
    private final List<Task> tasks = new ArrayList<>();
    private final TaskStorage storage;

    public TaskService(TaskStorage storage){
        this.storage = storage;
        tasks.addAll(storage.load());
    }

    public Task addTask (String title){
        Task task = new Task(title);
        tasks.add(task);
        saveToFile();
        return task;
    }

    public void completeTask(Task task){
        task.markCompleted();
        saveToFile();
    }

    public void deleteTask (Task task){
        tasks.remove(task);
        saveToFile();
    }

    public List<Task> getTasks(){
        return new ArrayList<>(tasks);
    }

    private void saveToFile(){
        try {
            storage.save(tasks);
        } catch (IOException e){
            System.out.println("Не удалось сохранить задачи: " + e.getMessage());
        }
    }
}
