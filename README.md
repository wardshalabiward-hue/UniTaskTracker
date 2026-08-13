**AI Disclosure**: This application was developed with the assistance of Claude AI.
# UniTaskTracker

### What problems does your application solve?

UniTaskTracker is a text-based Java application that helps university students to organise their academic tasks. Students often have to take several subjects at once, with each subject having different assignments, quizzes, exams and etc. This can be difficult to have a reminder on what to complete first.

This application allows a student to be able to create subjects, add coordinator details, add tasks to the subject, mark as complete, remove subjects, and view upcoming tasks. Incomplete tasks are also able to be collected from all subjects. Displayed in a due-date order, which helps the student focus on the most urgent work first.
### Structure of the Program

The program is organsied by using multiple classes with clear responsibilities. UniTaskTrackerApp is the main driver class and provides the text-based menu. Planner stores the student name and an ArrayList of subjects. Subject represents a university subject and stores its coordinator and tasks. Coordinator stores the name and email of the subject coordinator. Task represents an academic task with a title, due date, priority and completion status. Date stores day, month, and year values and compares dates. TaskLinkedList and TaskNode from a cursom linked list used to sort and process each tasks recursively. FileManager handles the saving and loading planner data using File I/O.

### How to Run the Application

Open the terminal in the main UniTaskTracker project folder.

Compile the program first by using:

- javac -cp "lib/junit-platform-console-standalone-1.7.2.jar:src" src/*.java

Run the application:

- java -cp src UniTaskTrackerApp

### How to Run the Unit Tests

Make sure the JUnit jar file is inside the lib folder. 

Compile the program and test file:

- javac -cp "lib/junit-platform-console-standalone-1.7.2.jar:src" src/*.java

Run the unit tests:

- java -jar lib/junit-platform-console-standalone-1.7.2.jar --class-path src --select-class UniTaskTrackerTest

