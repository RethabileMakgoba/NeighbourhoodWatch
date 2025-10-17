package NeighbourhoodWatch;
import java.time.LocalDateTime;

public class Report {
    private String reporter;
    private String description;
    private LocalDateTime timestamp;

    public Report(String reporter, String description) {
        this.reporter = reporter;
        this.description = description;
        this.timestamp = LocalDateTime.now();
    }

    public void display() {
        System.out.println("[" + timestamp + "] " + reporter + ": " + description);
    }
}

