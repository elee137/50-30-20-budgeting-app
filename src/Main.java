public class Main {

    public static void main(String[] args) {

        User user = new User("Ethan", 3000);

        Budget budget = new Budget(user.getMonthlyIncome());

        System.out.println("Needs: $" +
                budget.getNeedsBudget());

        System.out.println("Wants: $" +
                budget.getWantsBudget());

        System.out.println("Savings: $" +
                budget.getSavingsBudget());
    }
}
