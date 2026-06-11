import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// Class representation of a Weekly Log Entry
class LogEntry {
    int weekNum;
    String topics;
    String status;

    public LogEntry(int weekNum, String topics, String status) {
        this.weekNum = weekNum;
        this.topics = topics;
        this.status = status;
    }
}

public class DevOpsTracker {
    public static void main(String[] args) {
        System.out.println("Initializing DevOps Internship Tracker Application...");

        // 1. Using Collections (ArrayList) to store our weekly topics
        List<LogEntry> weeklyLogs = new ArrayList<>();

        // 2. Adding the data you've mastered so far
        weeklyLogs.add(new LogEntry(1, "Git & GitHub Fundamentals (SCM, PAT/SSH, Push/Pull)", "Completed"));
        weeklyLogs.add(new LogEntry(2, "Bash Shell Scripting (Vim, Shebang, Variables, Functions, Loops)", "Completed"));
        weeklyLogs.add(new LogEntry(3, "Cloud Infrastructure (AWS EC2, Security Groups, Key Pairs)", "Completed"));
        weeklyLogs.add(new LogEntry(4, "Core Networking (OSI Layers, TCP/UDP, Ports) & Linux Architecture", "Completed"));

        // 3. File I/O: Automatically writing this data out to a physical report file
        String fileName = "Internship_Report.md";
        
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("# 📋 DevOps Internship Weekly Progress Report\n\n");
            writer.write("| Week | Topics Covered | Status |\n");
            writer.write("| :--- | :--- | :--- |\n");

            // 4. For-Each Loop to iterate through our collection dynamically
            for (LogEntry log : weeklyLogs) {
                writer.write(String.format("| Week %d | %s | %s |\n", 
                    log.weekNum, log.topics, log.status));
            }

            System.out.println("Successfully generated report data inside: " + fileName);
            
        } catch (IOException e) {
            System.err.println("An error occurred while writing the file: " + e.getMessage());
        }
    }
}
