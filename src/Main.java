public class Main {

    public static void main(String[] args) {

        User user = new User("Ethan", 3000);

        Budget budget = new Budget(user.getMonthlyIncome());

        System.out.println("50/30/20 Budgeting Application");
        System.out.println("-----------------------------");

        System.out.println("User: " + user.getUsername());
        System.out.println("Monthly Income: $" + user.getMonthlyIncome());

        System.out.println("-----------------------------");

        System.out.println("Needs (50%): $" + budget.getNeedsBudget());
        System.out.println("Wants (30%): $" + budget.getWantsBudget());
        System.out.println("Savings (20%): $" + budget.getSavingsBudget());
    }
}
