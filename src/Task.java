public class Task {
    private final String title;
    private boolean completed;

    public Task(String title) {
        this(title, false);
    }


    public Task(String title, boolean completed) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Введите название задачи");
        }
        this.title = title.strip();
        this.completed = completed;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        this.completed = true;
    }

    public void markUncompleted() {
        this.completed = false;
    }

    @Override
    public String toString() {
        return (completed ? "[x] " : "[ ] ") + title;
    }
}