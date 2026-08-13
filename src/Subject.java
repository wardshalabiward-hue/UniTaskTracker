import java.util.ArrayList;

/**
 * Represents a university subject with coordinator details and a list of tasks.
 */
public class Subject {

    private String subjectCode;
    private String subjectName;
    private int creditPoints;
    private Coordinator coordinator;
    private ArrayList<Task> tasks;

    public Subject(String subjectCode, String subjectName, int creditPoints, Coordinator coordinator) {
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.creditPoints = creditPoints;
        this.coordinator = coordinator;
        this.tasks = new ArrayList<>();
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    /**
     * Removes a task by matching its title (case-insensitive).
     * 
     * @param title the title of the task to remove
     * @return true if the task was found and removed
     */
    public boolean removeTask(String title) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getTitle().equalsIgnoreCase(title)) {
                tasks.remove(i);
                return true;
            }
        }
        return false;
    }

    /**
     * Finds a task by matching its title
     * 
     * @param title the title of the task to find
     * @return the matching Task object, or null if it is not found
     */
    public Task findTask(String title) {
        for (Task task : tasks) {
            if (task.getTitle().equalsIgnoreCase(title)) {
                return task;
            }
        }
        return null;
    }

    /**
     * Counts how many tasks in this subject are not complete.
     * 
     * @return number of incomplete tasks
     */
    public int countIncompleteTasks() {
        int count = 0;
        for (Task task : tasks) {
            if (!task.isComplete()) {
                count++;
            }
        }
        return count;
    }

    /**
    * Adds all incomplete tasks from this subject to the given linked list.
    * 
    * @param list the TaskLinkedList to add tasks to
    */
    public void addIncompleteTasksToList(TaskLinkedList list) {
        for (Task task : tasks) {
            if (!task.isComplete()) {
                list.insertSorted(task);
            }
        }
    }

    public String getSubjectCode() {
        return subjectCode;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public int getCreditPoints() {
        return creditPoints;
    }

    public Coordinator getCoordinator() {
        return coordinator;
    }

    public ArrayList<Task> getTasks() {
        return tasks;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public void setCoordinator(Coordinator coordinator) {
        this.coordinator = coordinator;
    }

    /**
     * Converts subject details into a format suitable for file storage.
     * 
     * @return the subject data as a file-safe string
     */
    public String toFileString() {
        return subjectCode + "|" + subjectName + "|" + creditPoints 
                + "|" + coordinator.getName() + "|" + coordinator.getEmail();
    }

    @Override
    public String toString() {
        return "[" + subjectCode + "] " + subjectName + 
                " (" + creditPoints + " cp) | Coordinator: " + coordinator.getName() + 
                " | Pending tasks: " + countIncompleteTasks();
    }
}
