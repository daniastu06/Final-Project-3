
    // One expense: what it was, how much, and what category
public class Transaction {
    private String description;
    private double amount;
    private String category;

    public Transaction(String description, double amount, String category) {
        this.description = description;
        this.amount = amount;
        this.category = category;
    }

    public String getDescription() { return description; }
    public double getAmount() { return amount; }
    public String getCategory() { return category; }

    // This is the text that shows up in the list
    public String toString() {
        return category + " - " + description + " - $" + amount;
    }
}

