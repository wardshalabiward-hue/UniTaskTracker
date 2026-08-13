import java.io.*;

/**
 * Handles file input and output for saving and loading planner data.
 */
public class FileManager {

    private String filePath;

    public FileManager(String filePath) {
        this.filePath = filePath;
    }

    /**
     * Saves the planner's student name, subjects, and tasks to a text file
     * 
     * @param planner the Planner object containing the current data
     * @throws IOException if the file cannot be written
     */
    public void save(Planner planner) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(filePath));

        writer.write("STUDENT:" + planner.getStudentName());
        writer.newLine();

        for (Subject subject : planner.getSubjects()) {
            writer.write("SUBJECT:" + subject.toFileString());
            writer.newLine();

            for (Task task : subject.getTasks()) {
                writer.write("TASK:" + task.toFileString());
                writer.newLine();
            }
        }

        writer.close();
    }

    /**
     * Loads planner data from a text file and rebuilds the studnet, subjects, and tasks
     * 
     * @param defaultStudentName named used if no saved file exists
     * @return the loaded Planner, or a new Planner if no saved data exists already.
     * @throws IOException if the file cannot be read.
     */
    public Planner load(String defaultStudentName) throws IOException {
        File file = new File(filePath);

        if (!file.exists()) {
            return new Planner(defaultStudentName);
        }

        BufferedReader reader = new BufferedReader(new FileReader(file));
        Planner planner = null;
        Subject currentSubject = null;
        String line;

        while ((line = reader.readLine()) != null) {
            if (line.startsWith("STUDENT:")) {
                String studentName = line.substring("STUDENT:".length());
                planner = new Planner(studentName);

            } else if (line.startsWith("SUBJECT:")) {
                String[] parts = line.substring("SUBJECT:".length()).split("\\|");
                Coordinator coordinator = new Coordinator(parts[3], parts[4]);

                currentSubject = new Subject(
                        parts[0],
                        parts[1],
                        Integer.parseInt(parts[2]),
                        coordinator
                );

                if (planner != null) {
                    planner.addSubject(currentSubject);
                }

            } else if (line.startsWith("TASK:") && currentSubject != null) {
                Task task = Task.fromFileString(line.substring("TASK:".length()));
                currentSubject.addTask(task);
            }
        }

        reader.close();

        if (planner == null) {
            planner = new Planner(defaultStudentName);
        }

        return planner;
    }

    public String getFilePath() {
        return filePath;
    }
}