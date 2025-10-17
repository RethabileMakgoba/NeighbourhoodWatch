package NeighbourhoodWatch;
public class CommunityMember extends User {

    public CommunityMember(String username, String password) {
        super(username, password);
    }

    @Override
    public void displayMenu() {
        System.out.println("\n1. Report Suspicious Activity");
        System.out.println("2. View Reports");
        System.out.println("3. Logout");
    }

    public void reportActivity(ReportManager manager, String description) {
        Report report = new Report(this.username, description);
        manager.addReport(report);
        System.out.println("Report submitted and alert sent to community!");
    }
}
