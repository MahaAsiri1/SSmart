public class Task implements Comparable<Task> {
    private int id;
    private String title;
    private String description;
    private int priority;
    private String status;

    public Task(int id, String title, String description, int priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = "Pending";
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public int compareTo(Task other) {
        return Integer.compare(this.priority, other.priority);
    }

    @Override
    public String toString() {
        return "ID: " + id +
               "\nTitle: " + title +
               "\nDescription: " + description +
               "\nPriority: " + priority +
               "\nStatus: " + status +
               "\n-------------------------";
    }
}
