// Expense class represents money spent by the user
// It also inherits from the Transaction class
import java.time.LocalDate;

public class Expense extends Transaction {

    // Constructor for Expense
    public Expense(String category, double amount) {

        // Calling parent class constructor
        super(category, amount);
    }

    // Constructor for loading from file
    public Expense(String category, double amount, LocalDate date) {
        super(category, amount, date);
    }

    // Overriding method to display expense details
    @Override
    public void showDetails() {

        System.out.println("Expense - " + category + " : " + amount + " | Date: " + date);
    }
}