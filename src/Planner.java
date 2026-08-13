import java.util.ArrayList;

/**
 * Manages the student's subjects and provides methods for finding, filtering, 
 * and sorting academic tasks.
 */
public class Planner {
    
    private String studentName;
    private ArrayList<Subject> subjects;

    public Planner(String studentName) {
        this.studentName = studentName;
        this.subjects = new ArrayList<>();
    }

    public void addSubject(Subject subject) {
        subjects.add(subject);
    }

    /**
     * Removes a subject using its subject code
     * 
     * @param subjectCode the course code of the subject to remove
     * @return true if the subject was found and removed
     */
    public boolean removeSubject(String subjectCode) {
        for (int i = 0; i < subjects.size(); i++) {
            if (subjects.get(i).getSubjectCode().equalsIgnoreCase(subjectCode)) {
                subjects.remove(i);
                return true;
            }
        }
        return false;
    }

    /**
     * Finds a subject using its subject code
     * 
     * @param subjectCode the course code to look for
     * @return the matching Subject code, null if not found
     */
    public Subject findSubject(String subjectCode) {
        for (Subject subject: subjects) {
            if (subject.getSubjectCode().equalsIgnoreCase(subjectCode)) {
                return subject;
            }
        }
        return null;
    }

    /**
     * Collects all incomplete tasks and stores them in due-date order
     * 
     * @return a sorted TaskLinkedList of incomplete tasks
     */
    public TaskLinkedList getAllIncompleteSorted() {
        TaskLinkedList list = new TaskLinkedList();
        for (Subject subject : subjects) {
            subject.addIncompleteTasksToList(list);
        }
        return list;
    }

    /**
     * Counts all Incomplete tasks across all subjects
     * 
     * @return total number of incomplete tasks
     */
    public int getTotalIncompleteTasks() {
        int total = 0;
        for (Subject subject : subjects) {
            total += subject.countIncompleteTasks();
        }
        return total;
    }

    /**
     * Finds all tasks with a matching priority level
     * 
     * @param priority priority the priority level to filer for
     * @return an ArrayList of tasks with the selected priority
     */
    public ArrayList<Task> getTasksByPriority(int priority) {
        ArrayList<Task> result = new ArrayList<>();
        for (Subject subject : subjects) {
            for (Task task : subject.getTasks()) {
                if (task.getPriority() == priority) {
                    result.add(task);
                }
            }
        }
        return result;
    }

    public String getStudentName() {
        return studentName;
    }

    public ArrayList<Subject> getSubjects() {
        return subjects;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    @Override
    public String toString() {
        return "Planner for: " + studentName
                + " | Subjects: " + subjects.size()
                + " | Total pending tasks: " + getTotalIncompleteTasks();
    }
}
