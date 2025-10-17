package NeighbourhoodWatch;
import java.util.ArrayList;
import java.util.List;

    public class ReportManager {
        private List<Report> reports;

        public ReportManager() {
            this.reports = new ArrayList<>();
        }

        public void addReport(Report report) {
            reports.add(report);
            sendAlert(report);
        }

        public void showAllReports() {
            if (reports.isEmpty()) {
                System.out.println("No reports yet.");
            } else {
                for (Report r : reports) {
                    r.display();
                }
            }
        }

        private void sendAlert(Report report) {
            System.out.println("ALERT TO COMMUNITY: New suspicious activity reported by " + report);
        }
    }


