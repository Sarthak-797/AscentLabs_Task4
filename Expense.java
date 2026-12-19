package task4;

public class Expense {

    private String paidBy;
    private double amount;
    private String description;

    public Expense(String paidBy, double amount, String description) {
        this.paidBy = paidBy;
        this.amount = amount;
        this.description = description;
    }

    public String getPaidBy() {
        return paidBy;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public void displayExpense() {
        System.out.println(
            paidBy + " paid Rs." + String.format("%.2f", amount)
            + " for " + description
        );
    }
}
