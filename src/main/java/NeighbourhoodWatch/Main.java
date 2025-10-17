package NeighbourhoodWatch;
import java.util.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Map<String, CommunityMember> members = new HashMap<>();
    private static ReportManager reportManager = new ReportManager();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Neighbourhood Watch ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> registerUser();
                case 2 -> loginUser();
                case 3 -> System.exit(0);
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void registerUser() {
        System.out.print("Choose a username: ");
        String username = scanner.nextLine();
        if (members.containsKey(username)) {
            System.out.println("Username already taken.");
            return;
        }

        System.out.print("Choose a password: ");
        String password = scanner.nextLine();
        members.put(username, new CommunityMember(username, password));
        System.out.println("***Registration successful!***");
    }

    private static void loginUser() {
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        CommunityMember member = members.get(username);
        if (member != null && member.authenticate(password)) {
            System.out.println("\n***Login successful!***");
            userSession(member);
        } else {
            System.out.println("Invalid credentials.");
        }
    }

    private static void userSession(CommunityMember member) {
        while (true) {
            member.displayMenu();
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter description of activity: ");
                    String desc = scanner.nextLine();
                    member.reportActivity(reportManager, desc);
                }
                case 2 -> reportManager.showAllReports();
                case 3 -> {
                    System.out.println("Logged out.");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
