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

    public double getRemainingBudget(
            ExpenseCategory category, Budget budget) {

        double categoryBudget = 0;

        switch (category) {
            case NEEDS:
                categoryBudget = budget.getNeedsBudget();
                break;

            case WANTS:
                categoryBudget = budget.getWantsBudget();
                break;

            case SAVINGS:
                categoryBudget = budget.getSavingsBudget();
                break;
        }

        return categoryBudget - getTotalSpent(category);
    }

    public ArrayList<Expense> getExpenses() {
        return new ArrayList<>(expenses);
    }
}
