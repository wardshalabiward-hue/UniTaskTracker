/**
 * Represents a custom linked list of tasks
 * The list is used to store tasks in due-date order and process them recursively
 */
public class TaskLinkedList {
    
    private TaskNode head;
    private int size;

    public TaskLinkedList() {
        head = null;
        size = 0;
    }

    /**
     * Inserts a task into the list while keeping tasks sorted by due date.
     * 
     * @param task the task to insert
     */
    public void insertSorted(Task task) {
        TaskNode newNode = new TaskNode(task);

        if (head == null || task.getDueDate().isBefore(head.getTask().getDueDate())) {
            newNode.setNext(head);
            head = newNode;
        } else {
            TaskNode current = head;
            while (current.getNext() != null && !task.getDueDate().isBefore(current.getNext().getTask().getDueDate())) {
                current = current.getNext();
            }
            newNode.setNext(current.getNext());
            current.setNext(newNode);
        }
        size++;
    }

    /**
     * Removes a task by matching its title
     * 
     * @param title the title of the task to remove
     * @return true if the task was found and removed
     */
    public boolean removeByTitle(String title) {
        if (head == null) {
            return false;
        }

        if (head.getTask().getTitle().equalsIgnoreCase(title)) {
            head = head.getNext();
            size--;
            return true;
        }

        TaskNode current = head;
        while (current.getNext() != null) {
            if (current.getNext().getTask().getTitle().equalsIgnoreCase(title)) {
                current.setNext(current.getNext().getNext());
                size--;
                return true;
            }
            current = current.getNext();
        }
        return false;
    }

    /**
     * Recursively counts the number of incomplete tasks in the list.
     * 
     * @param node the current node in the recursive count
     * @return number of incomplete tasks from this node onward
     */
    public int countIncomplete(TaskNode node) {
        if (node == null) {
            return 0;
        }
        int current = node.getTask().isComplete() ? 0 : 1;
        return current + countIncomplete(node.getNext());
    }

    /**
     * Recursively searches for a task by its title from the given node onward.
     * 
     * @param node the current node in the recursion
     * @param title the title to search for
     * @return the matching Task object, or null if not found
     */
    public Task findByTitle(TaskNode node, String title) {
        if (node == null) {
            return null;
        }

        if (node.getTask().getTitle().equalsIgnoreCase(title)) {
            return node.getTask();
        }
        return findByTitle(node.getNext(), title);
    }

    /**
     * Recursively creates a formatted list of tasks.
     * 
     * @param node the current node to print
     * @param index the displayed number of the current task
     * @return a formatted string containing tasks from this node and onwards
     */
    public String toStringRecursive(TaskNode node, int index) {
        if (node == null) {
            return "";
        }
        return index + ". " + node.getTask().toString() + "\n" + toStringRecursive(node.getNext(), index + 1);
    }

    public TaskNode getHead() {
        return head;
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        head = null;
        size = 0;
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "  (no tasks)";
        }
        return toStringRecursive(head, 1);
    }
}
