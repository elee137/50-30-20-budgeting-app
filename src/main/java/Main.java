public class Main {

    public static void main(String[] args) {

        // Create a user
        User user = new User("Ethan", 3000);

        // Create the budget
        Budget budget = new Budget(user.getMonthlyIncome());

        System.out.println("50/30/20 Budgeting Application");
        System.out.println("-----------------------------");

        System.out.println("User: " + user.getUsername());
        System.out.println("Monthly Income: $" + user.getMonthlyIncome());

        System.out.println("-----------------------------");

        // Display budget calculations
        System.out.println("Needs (50%): $" + budget.getNeedsBudget());
        System.out.println("Wants (30%): $" + budget.getWantsBudget());
        System.out.println("Savings (20%): $" + budget.getSavingsBudget());

        // Create expense manager
        BudgetManager manager = new BudgetManager();

        // Add example expenses
        manager.addExpense(new Expense("Rent", 800, ExpenseCategory.NEEDS));
        manager.addExpense(new Expense("Groceries", 200, ExpenseCategory.NEEDS));
        manager.addExpense(new Expense("Entertainment", 100, ExpenseCategory.WANTS));

        System.out.println("-----------------------------");
        System.out.println("Expense Summary");

        // Display spending
        System.out.println("Needs Spent: $" +
                manager.getTotalSpent(ExpenseCategory.NEEDS));

        System.out.println("Wants Spent: $" +
                manager.getTotalSpent(ExpenseCategory.WANTS));

        // Display remaining budgets
        System.out.println("Needs Remaining: $" +
                manager.getRemainingBudget(ExpenseCategory.NEEDS, budget));

        System.out.println("Wants Remaining: $" +
                manager.getRemainingBudget(ExpenseCategory.WANTS, budget));

        // Save user data
        DataManager dataManager = new DataManager(user, manager);

        dataManager.save();

        // Load previously saved data
        dataManager.load();

        System.out.println("Loaded Expenses: " +
                dataManager.getBudgetManager().getExpenses().size());
    }
}
