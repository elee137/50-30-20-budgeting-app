import java.util.ArrayList;

public class BudgetManager {

    private ArrayList<Expense> expenses;

    public BudgetManager() {
        expenses = new ArrayList<>();
    }

    public void addExpense(Expense expense) {
        expenses.add(expense);
    }

    public double getTotalSpent(ExpenseCategory category) {

        double total = 0;

        for (Expense expense : expenses) {

            if (expense.getCategory() == category) {
                total += expense.getAmount();
            }
        }

        return total;
    }
}
