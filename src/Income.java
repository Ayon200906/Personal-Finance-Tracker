// Income class represents money coming into the system
// It inherits properties from the Transaction class
import java.time.LocalDate;

public class Income extends Transaction {

    // Constructor for Income
    public Income(String category, double amount) {

        // Calling parent class constructor
        super(category, amount);
    }

    // Constructor for loading from file
    public Income(String category, double amount, LocalDate date) {
        super(category, amount, date);
    }

    // Overriding method to display income details
    @Override
    public void showDetails() {

        System.out.println("Income - " + category + " : " + amount + " | Date: " + date);
    }
}