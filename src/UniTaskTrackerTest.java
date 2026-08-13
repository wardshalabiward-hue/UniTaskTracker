import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UniTaskTrackerTest {

    @Test
    public void testDateToString() {
        Date date = new Date(5, 6, 2026);
        assertEquals("05/06/2026", date.toString());
    }

    @Test
    public void testDateIsBefore() {
        Date earlier = new Date(1, 1, 2026);
        Date later = new Date(1, 1, 2027);
        assertTrue(earlier.isBefore(later));
    }

    @Test
    public void testDateIsNotBefore() {
        Date earlier = new Date(1, 1, 2026);
        Date later = new Date(1, 1, 2027);
        assertFalse(later.isBefore(earlier));
    }

    @Test
    public void testDateFromFileString() {
        Date date = Date.fromFileString("15/6/2026");
        assertEquals(15, date.getDay());
        assertEquals(6, date.getMonth());
        assertEquals(2026, date.getYear());
    }

    @Test
    public void testTaskDefaultNotComplete() {
        Task task = new Task("Assignment 1", new Date(10, 6, 2026), 3);
        assertFalse(task.isComplete());
    }

    @Test
    public void testTaskMarkComplete() {
        Task task = new Task("Assignment 1", new Date(10, 6, 2026), 3);
        task.markComplete();
        assertTrue(task.isComplete());
    }

    @Test
    public void testTaskMarkIncomplete() {
        Task task = new Task("Assignment 1", new Date(10, 6, 2026), 3);
        task.markComplete();
        task.markIncomplete();
        assertFalse(task.isComplete());
    }

    @Test
    public void testTaskGetPriorityLevel() {
        Task lowTask = new Task("Task 1", new Date(1, 1, 2026), 1);
        Task medTask = new Task("Task 2", new Date(1, 1, 2026), 2);
        Task highTask = new Task("Task 3", new Date(1, 1, 2026), 3);

        assertEquals("Low", lowTask.getPriorityLevel());
        assertEquals("Medium", medTask.getPriorityLevel());
        assertEquals("High", highTask.getPriorityLevel());
    }

    @Test
    public void testTaskFromFileString() {
        Task task = Task.fromFileString("Quiz 1, 7/7/2026, 2, true");
        assertEquals("Quiz 1", task.getTitle());
        assertTrue(task.isComplete());
        assertEquals(2, task.getPriority());
    }

    @Test
    public void testSubjectAddTask() {
        Coordinator coordinator = new Coordinator("Dr Ward", "ward@mq.edu.au");
        Subject subject = new Subject("COMP1010", "Fundamentals", 10, coordinator);

        subject.addTask(new Task("Assignment 1", new Date(10, 6, 2026), 3));

        assertEquals(1, subject.getTasks().size());
    }

    @Test
    public void testSubjectRemoveTask() {
        Coordinator coordinator = new Coordinator("Dr Smith", "smith@mq.edu.au");
        Subject subject = new Subject("COMP1010", "Fundamentals", 10, coordinator);

        subject.addTask(new Task("Assignment 1", new Date(10, 6, 2026), 3));
        boolean removed = subject.removeTask("Assignment 1");

        assertTrue(removed);
        assertEquals(0, subject.getTasks().size());
    }

    @Test
    public void testSubjectRemoveTaskNotFound() {
        Coordinator coordinator = new Coordinator("Dr Smith", "smith@mq.edu.au");
        Subject subject = new Subject("COMP1010", "Fundamentals", 10, coordinator);

        boolean removed = subject.removeTask("Nonexistent Task");

        assertFalse(removed);
    }

    @Test
    public void testSubjectCountIncompleteTasks() {
        Coordinator coordinator = new Coordinator("Dr Smith", "smith@mq.edu.au");
        Subject subject = new Subject("COMP1010", "Fundamentals", 10, coordinator);

        subject.addTask(new Task("Task 1", new Date(6, 6, 2026), 1));
        subject.addTask(new Task("Task 2", new Date(20, 6, 2026), 2));
        subject.getTasks().get(0).markComplete();

        assertEquals(1, subject.countIncompleteTasks());
    }

    @Test
    public void testLinkedListInsertSorted() {
        TaskLinkedList list = new TaskLinkedList();

        list.insertSorted(new Task("Earlier Task", new Date(1, 6, 2026), 2));
        list.insertSorted(new Task("Later Task", new Date(15, 6, 2026), 1));

        assertEquals("Earlier Task", list.getHead().getTask().getTitle());
    }

    @Test
    public void testLinkedListCountIncomplete() {
        TaskLinkedList list = new TaskLinkedList();

        Task task1 = new Task("Task 1", new Date(1, 6, 2026), 1);
        Task task2 = new Task("Task 2", new Date(2, 6, 2026), 2);

        task1.markComplete();

        list.insertSorted(task1);
        list.insertSorted(task2);

        assertEquals(1, list.countIncomplete(list.getHead()));
    }

    @Test
    public void testLinkedListFindByTitle() {
        TaskLinkedList list = new TaskLinkedList();

        list.insertSorted(new Task("Find Me", new Date(1, 6, 2026), 1));
        Task found = list.findByTitle(list.getHead(), "Find Me");

        assertNotNull(found);
        assertEquals("Find Me", found.getTitle());
    }

    @Test
    public void testLinkedListFindByTitleNotFound() {
        TaskLinkedList list = new TaskLinkedList();

        list.insertSorted(new Task("Task 1", new Date(1, 6, 2026), 1));
        Task found = list.findByTitle(list.getHead(), "Nonexistent");

        assertNull(found);
    }

    @Test
    public void testPlannerGetAllIncompleteSorted() {
        Planner planner = new Planner("Student");

        Coordinator coordinator = new Coordinator("Dr Smith", "smith@mq.edu.au");
        Subject subject = new Subject("COMP1010", "Fundamentals", 10, coordinator);

        Task laterTask = new Task("Later Task", new Date(20, 6, 2026), 2);
        Task earlierTask = new Task("Earlier Task", new Date(5, 6, 2026), 3);
        Task completedTask = new Task("Completed Task", new Date(1, 6, 2026), 1);
        completedTask.markComplete();

        subject.addTask(laterTask);
        subject.addTask(earlierTask);
        subject.addTask(completedTask);
        planner.addSubject(subject);

        TaskLinkedList list = planner.getAllIncompleteSorted();

        assertEquals(2, list.getSize());
        assertEquals("Earlier Task", list.getHead().getTask().getTitle());
    }

    @Test
    public void testPlannerFindSubjectNotFound() {
        Planner planner = new Planner("Student");

        Subject result = planner.findSubject("COMP9999");

        assertNull(result);
    }

    @Test
    public void testFileManagerSaveAndLoad() throws Exception {
        FileManager fileManager = new FileManager("data/test_tasks.txt");

        Planner planner = new Planner("Ward");
        Coordinator coordinator = new Coordinator("Dr Ward", "ward@mq.edu.au");
        Subject subject = new Subject("COMP1010", "Fundamentals", 10, coordinator);

        subject.addTask(new Task("Assignment 1", new Date(10, 6, 2026), 3));
        planner.addSubject(subject);

        fileManager.save(planner);
        Planner loadedPlanner = fileManager.load("Student");

        assertEquals("Ward", loadedPlanner.getStudentName());
        assertEquals(1, loadedPlanner.getSubjects().size());
        assertEquals("COMP1010", loadedPlanner.getSubjects().get(0).getSubjectCode());
        assertEquals(1, loadedPlanner.getSubjects().get(0).getTasks().size());
    }
}