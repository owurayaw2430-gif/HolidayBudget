import java.util.Scanner;

public class HolidayBudget {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your total holiday budget ($): ");
        double totalBudget = scanner.nextDouble();
        scanner.nextLine(); // consume newline

        while (totalBudget <= 0) {
            System.out.print("Budget must be greater than $0. Enter total budget ($): ");
            totalBudget = scanner.nextDouble();
            scanner.nextLine();
        }

        String[] categories = {"Gifts", "Travel", "Food & Hosting"};
        double grandTotalSpent = 0.0;

        System.out.println("\n=== HOLIDAY BUDGET TRACKER ===");

        // Outer loop: goes through each holiday spending category
        for (int i = 0; i < categories.length; i++) {
            System.out.print("\nHow many items/expenses for " + categories[i] + "? ");
            int itemCount = scanner.nextInt();
            scanner.nextLine();

            while (itemCount < 0) {
                System.out.print("Item count cannot be negative. Enter again: ");
                itemCount = scanner.nextInt();
                scanner.nextLine();
            }

            double categoryTotal = 0.0;

            // Inner loop: collects each expense within the current category
            for (int j = 1; j <= itemCount; j++) {
                System.out.print("  Enter cost for " + categories[i] + " item #" + j + " ($): ");
                double cost = scanner.nextDouble();
                scanner.nextLine();

                while (cost < 0) {
                    System.out.print("  Cost cannot be negative. Enter cost again ($): ");
                    cost = scanner.nextDouble();
                    scanner.nextLine();
                }

                categoryTotal += cost;
            }

            grandTotalSpent += categoryTotal;
            System.out.printf("Subtotal for %s: $%.2f%n", categories[i], categoryTotal);
        }

        double remaining = totalBudget - grandTotalSpent;

        System.out.println("\n=== BUDGET SUMMARY ===");
        System.out.printf("Total Budget: $%.2f%n", totalBudget);
        System.out.printf("Total Spent:  $%.2f%n", grandTotalSpent);

        if (remaining > 0) {
            System.out.printf("Under budget! You have $%.2f remaining.%n", remaining);
        } else if (remaining < 0) {
            System.out.printf("Over budget! You went $%.2f over your limit.%n", Math.abs(remaining));
        } else {
            System.out.println("Spot on! You spent your exact budget.");
        }

        scanner.close();
    }
}
