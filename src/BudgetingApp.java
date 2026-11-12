
import java.util.Scanner;

public class BudgetingApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("==============================");
        System.out.println("  MY 50/30/20 BUDGETING APP");
        System.out.println("==============================");

        System.out.print("Enter your monthly income: $");

        double income = input.nextDouble();

        if (income <= 0) {
            System.out.println("Please enter an amount greater than zero.");
            input.close();
            return;
        }

        // Calculate the three budget categories
        double needs = income * 0.50;
        double wants = income * 0.30;
        double savings = income * 0.20;

        // Display the budget results
        System.out.println("\nYour Monthly Budget:");
        System.out.println("------------------------------");

        System.out.printf("Needs (50%%):   $%.2f%n", needs);
        System.out.printf("Wants (30%%):   $%.2f%n", wants);
        System.out.printf("Savings (20%%): $%.2f%n", savings);

        System.out.println("------------------------------");
        System.out.println("Thank you for using my app!");

        input.close();
    }
}
