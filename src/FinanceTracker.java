import java.util.*;
import java.io.*;
import java.time.LocalDate;

// Class that manages all transactions
public class FinanceTracker implements FileManager {

    // ArrayList to store all transactions, made private for encapsulation
    private ArrayList<Transaction> transactions = new ArrayList<>();

    // Method to add transaction to list
    public void addTransaction(Transaction t) {
        transactions.add(t);
    }

    // Method to display all transactions
    public void showTransactions() {
        for (Transaction t : transactions) {
            t.showDetails();
        }
    }

    // Method to calculate balance
    public double getBalance() {

        double income = 0;
        double expense = 0;

        // Loop through transactions
        for (Transaction t : transactions) {

            // Check if transaction is income
            if (t instanceof Income)
                income += t.getAmount();

                // Check if transaction is expense
            else if (t instanceof Expense)
                expense += t.getAmount();
        }

        // Return remaining balance
        return income - expense;
    }

    // Method to save data to file
    @Override
    public void saveData(String data) {

        try {
            FileWriter fw = new FileWriter("finance.txt", true);
            fw.write(data + "\n");
            fw.close();

        } catch (Exception e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    // Method to load data from file
    @Override
    public void loadData() {
        try {
            File file = new File("finance.txt");
            if (!file.exists()) {
                return; // Nothing to load yet
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String type = parts[0];
                    String category = parts[1];
                    double amount = Double.parseDouble(parts[2]);
                    LocalDate date = LocalDate.parse(parts[3]);

                    if (type.equals("Income")) {
                        transactions.add(new Income(category, amount, date));
                    } else if (type.equals("Expense")) {
                        transactions.add(new Expense(category, amount, date));
                    }
                }
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }
}