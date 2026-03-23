import java.util.*;

// Main class where program execution starts
public class Main {

    public static void main(String[] args) {

        // Scanner object for user input
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);

        // Create FinanceTracker object
        FinanceTracker tracker = new FinanceTracker();
        
        // Load data on startup
        tracker.loadData();

        while (true) {

            // Display menu
            System.out.println("\n1 Add Income");
            System.out.println("2 Add Expense");
            System.out.println("3 View Transactions");
            System.out.println("4 View Balance");
            System.out.println("5 Exit");

            int choice = 0;
            try {
                String input = sc.nextLine();
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {

                case 1:
                    try {
                        System.out.print("Category: ");
                        String ic = sc.nextLine();

                        System.out.print("Amount: ");
                        double ia = Double.parseDouble(sc.nextLine());

                        // Create income object
                        Income income = new Income(ic, ia);

                        tracker.addTransaction(income);
                        tracker.saveData(income.toCSV()); // Persist data
                        System.out.println("Income added successfully!");
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount entered. Please use a number.");
                    }
                    break;

                case 2:
                    try {
                        System.out.print("Category: ");
                        String ec = sc.nextLine();

                        System.out.print("Amount: ");
                        double ea = Double.parseDouble(sc.nextLine());

                        // Create expense object
                        Expense expense = new Expense(ec, ea);

                        tracker.addTransaction(expense);
                        tracker.saveData(expense.toCSV()); // Persist data
                        System.out.println("Expense added successfully!");
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount entered. Please use a number.");
                    }
                    break;

                case 3:
                    // Show all transactions
                    tracker.showTransactions();
                    break;

                case 4:
                    // Display balance
                    System.out.println("Balance: " + tracker.getBalance());
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}