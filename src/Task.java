/**
 * Represents an academic task with a due date, priority, and completion status.
 */
public class Task {
    
    private Date dueDate;
    private String title;
    private int priority;
    private boolean complete;

    public Task(String title, Date dueDate, int priority) {
        this.title = title;
        this.dueDate = dueDate;
        this.priority = priority;
        this.complete = false;
    }

    public String getTitle() {
        return title;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public int getPriority() {
        return priority;
    }

    public boolean isComplete() {
        return complete;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void markComplete() {
        complete = true;
    }

    public void markIncomplete() {
        complete = false;
    }

    /**
     * Converts the numeric priority into a readable level
     * 
     * @return "Low", "Medium", "High", or "Unknown"
     */
    public String getPriorityLevel() {
        if (priority == 1) {
            return "Low";
        } else if (priority == 2) {
            return "Medium";
        } else if (priority == 3) {
            return "High";
        }

        return "Unknown";
    }

    /**
     * Converts the task into a simple format for file storage
     * 
     * @return the task data as a comma-separated string
     */
    public String toFileString() {
        return title + "," + dueDate.toFileString() + "," + priority + "," + complete;
    }

    /**
     * Creates a Task object from a saved file string.
     * 
     * @param text the saved task string
     * @return a Task object created from the saved string
     */
    public static Task fromFileString(String text) {
        String[] parts = text.split(",");

        String title = parts[0].trim();
        Date dueDate = Date.fromFileString(parts[1].trim());
        int priority = Integer.parseInt(parts[2].trim());
        boolean complete = Boolean.parseBoolean(parts[3].trim());

        Task task = new Task(title, dueDate, priority);

        if (complete) {
            task.markComplete();
        }

        return task;
    }

    @Override
    public String toString() {
        String status;

        if (complete) {
            status = "Complete";
        } else {
            status = "Incomplete";
        }

        return title + " | Due: " + dueDate + " | Priority: " + getPriorityLevel()
        + " | Status: " + status;
    }
}
