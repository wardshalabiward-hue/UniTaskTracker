import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Driver class for the UniTaskTracker for the text-based application
 */
public class UniTaskTrackerApp {
    
    private static Scanner scanner = new Scanner(System.in);
    private static Planner planner;
    private static FileManager fileManager;

    public static void main(String[] args) {
        fileManager = new FileManager("data/tasks.txt");

        try {
            planner = fileManager.load("Student");
        } catch (IOException e) {
            planner = new Planner("Student");
            System.out.println("Could not load saved data. New planner starting.");
        }

        System.out.println("Welcome to UniTaskTracker, " + planner.getStudentName() + "!");

        boolean running = true;

        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            if (choice == 1) {
                viewSubjects();
            } else if (choice == 2) {
                addSubject();
            } else if (choice == 3) {
                addTask();
            } else if (choice == 4) {
                markTaskComplete();
            } else if (choice == 5) {
                viewAllUpcomingTasks();
            } else if (choice == 6) {
                viewTasksByPriority();
            } else if (choice == 7) {
                removeSubject();
            } else if (choice == 8) {
                saveExit();
                running = false;
            } else {
                System.out.println("Invalid. Please try again.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n=====UniTaskTracker=====");
        System.out.println("1. View all subjects");
        System.out.println("2. Add a subject");
        System.out.println("3. Add a task to a subject");
        System.out.println("4. Mark a task as complete");
        System.out.println("5. View all upcoming tasks");
        System.out.println("6. View tasks by priority");
        System.out.println("7. Remove a subject");
        System.out.println("8. Save and exit");
        System.out.println("==========================");
    }

    private static void viewSubjects() {
        ArrayList<Subject> subjects = planner.getSubjects();

        if (subjects.isEmpty()) {
            System.out.println("No Subjects added.");
            return;
        }

        System.out.println("\n--- Your Subjects ---");
        for (int i = 0; i < subjects.size(); i++) {
            System.out.println((i + 1) + ". " + subjects.get(i));
        }
    }

    private static void addSubject() {
        System.out.println("\n--- Add Subject ---");
        String code = readString("Enter subject code (e.g. COMP1010): ");
        String name = readString("Enter subject name: ");
        int credits  = readInt("Enter credit points: ");
        String coordinatorName  = readString("Enter coordinator name: ");
        String coordinatorEmail = readString("Enter coordinator email: ");

        Coordinator coordinator = new Coordinator(coordinatorName, coordinatorEmail);
        Subject subject = new Subject(code, name, credits, coordinator);
        planner.addSubject(subject);

        System.out.println("Subject added successfully!");
    }

    private static void addTask() {
        System.out.println("\n--- Add Task ---");
        String code = readString("Enter subject code: ");
        Subject subject = planner.findSubject(code);

        if (subject == null) {
            System.out.println("Subject not found.");
            return;
        }

        String title = readString("Enter task title: ");

        int day = readInt("Enter due day (1-31): ");
        while (day < 1 || day > 31) {
            System.out.println("Invalid day. Please enter a number from 1 to 31.");
            day = readInt("Enter due day (1-31): ");
        }

        int month = readInt("Enter due month (1-12): ");
        while (month < 1 || month > 12) {
            System.out.println("Invalid month. Please enter a number from 1 to 12.");
            month = readInt("Enter due month (1-12): ");
        }

        int year = readInt("Enter due year (e.g. 2026): ");

        int priority = readInt("Enter priority (1=Low, 2=Medium, 3=High): ");
        while (priority < 1 || priority > 3) {
            System.out.println("Invalid priority. Please enter 1, 2, or 3.");
            priority = readInt("Enter priority (1=Low, 2=Medium, 3=High): ");
        }

        Date dueDate = new Date(day, month, year);
        Task task = new Task(title, dueDate, priority);
        subject.addTask(task);  

        System.out.println("Task added.");
    }

    private static void markTaskComplete() {
        System.out.println("\n--- Mark Task Complete ---");
        String code = readString("Enter subject code: ");
        Subject subject = planner.findSubject(code);

        if (subject == null) {
            System.out.println("Subject not found. ");
            return;
        }

        String title = readString("Enter task title: ");
        Task task = subject.findTask(title);

        if (task == null) {
            System.out.println("Task not found.");
            return;
        }

        task.markComplete();
        System.out.println("Task marked as complete!");
    }

    private static void viewAllUpcomingTasks() {
        TaskLinkedList upcomingTasks = planner.getAllIncompleteSorted();

        if (upcomingTasks.isEmpty()) {
            System.out.println("No upcoming tasks!");
            return;
        }

        System.out.println("\n--- Upcoming Tasks (sorted by due date) ---");
        System.out.print(upcomingTasks);
    }

    private static void viewTasksByPriority() {
        int priority = readInt("Enter priority to filter (1=Low, 2=Medium, 3=High): ");
        ArrayList<Task> tasks = planner.getTasksByPriority(priority);

        if (tasks.isEmpty()) {
            System.out.println("No tasks found with that priority.");
            return;
        }

        System.out.println("\n--- Tasks by Priority ---");
        for(int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    private static void removeSubject() {
        System.out.println("\n--- Remove Subject ---");
        String code = readString("Enter subject code to remove: ");
        boolean removed = planner.removeSubject(code);

        if(removed) {
            System.out.println("Subject removed successfully!");
        } else {
            System.out.println("Subject not found");
        }
    }

    private static void saveExit() {
        try {
            fileManager.save(planner);
            System.out.println("Planner saved. Goodbye!");
        } catch (IOException e) {
            System.out.println("Could not save planner: " + e.getMessage());
        }
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while(!scanner.hasNextInt()) {
            System.out.print("Please enter a number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
}
