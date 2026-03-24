import java.util.ArrayList;
import java.util.Scanner;

public class ComplaintTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> complaints = new ArrayList<>();

        System.out.println("Complaint Tracking System");
        System.out.println("Enter complaint type: late, wrong, missing, rude");
        System.out.println("Type 'done' to finish.");

        // Input loop
        while (true) {
            System.out.print("Enter complaint: ");
            String input = sc.nextLine().trim().toLowerCase();

            if (input.equals("done")) {
                break;
            }

            if (input.equals("late") || input.equals("wrong") ||
                input.equals("missing") || input.equals("rude")) {
                complaints.add(input);
            } else {
                System.out.println("Invalid complaint type. Try again.");
            }
        }

        // Counters
        int lateCount = 0;
        int wrongCount = 0;
        int missingCount = 0;
        int rudeCount = 0;

        // Count complaints
        for (String c : complaints) {
            if (c.equals("late")) {
                lateCount++;
            } else if (c.equals("wrong")) {
                wrongCount++;
            } else if (c.equals("missing")) {
                missingCount++;
            } else if (c.equals("rude")) {
                rudeCount++;
            }
        }

        int total = complaints.size();

        // Output results
        System.out.println("\nComplaint Summary");
        System.out.println("Total complaints: " + total);
        System.out.println("Late deliveries: " + lateCount);
        System.out.println("Wrong orders: " + wrongCount);
        System.out.println("Missing items: " + missingCount);
        System.out.println("Rude service: " + rudeCount);

        // Find most common
        if (total == 0) {
            System.out.println("Most common complaint: None");
        } else {
            String mostCommon = "late";
            int max = lateCount;

            if (wrongCount > max) {
                max = wrongCount;
                mostCommon = "wrong";
            }

            if (missingCount > max) {
                max = missingCount;
                mostCommon = "missing";
            }

            if (rudeCount > max) {
                max = rudeCount;
                mostCommon = "rude";
            }

            System.out.println("Most common complaint: " + mostCommon);
        }

        sc.close();
    }
}
