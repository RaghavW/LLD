package models;

// Ideally made using a Builder - learn what this mean and why it should be ideally like this.
public class Expense {
    private String expense_id;
    private String trip_id;
    private Double amount;
    private ExpenseType expense_type;

    public Expense(String expense_id, String trip_id, Double amount, ExpenseType expense_type) {
        this.expense_id = expense_id;
        this.trip_id = trip_id;
        this.amount = amount;
        this.expense_type = expense_type;
    }

    public String getExpense_id() {
        return expense_id;
    }

    public String getTrip_id() {
        return trip_id;
    }

    public Double getAmount() {
        return amount;
    }

    public ExpenseType getExpense_type() {
        return expense_type;
    }
}
