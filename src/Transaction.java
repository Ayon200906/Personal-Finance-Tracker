import java.time.LocalDate; // Import LocalDate class to store date

// Base class representing a general financial transaction
public class Transaction {

    // Category of transaction (Food, Salary, Rent etc.)
    protected String category;

    // Amount of money involved in the transaction
    protected double amount;

    // Date when the transaction was created
    protected LocalDate date;

    // Constructor to initialize transaction details
    public Transaction(String category, double amount) {
        this.category = category;
        this.amount = amount;

        // Automatically store the current date
        this.date = LocalDate.now();
    }

    // Constructor for loading from file
    public Transaction(String category, double amount, LocalDate date) {
        this.category = category;
        this.amount = amount;
        this.date = date;
    }

    // Method to display transaction details
    public void showDetails() {
        System.out.println(category + " : " + amount + " | Date: " + date);
    }

    // Getter method to return transaction amount
    public double getAmount() {
        return amount;
    }

    // Convert transaction to a comma-separated format for saving
    public String toCSV() {
        return this.getClass().getSimpleName() + "," + category + "," + amount + "," + date;
    }
}