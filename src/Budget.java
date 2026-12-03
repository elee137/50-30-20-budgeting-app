
public class Budget {

    private double income;

    public Budget(double income) {
        this.income = income;
    }

    public double getNeedsBudget() {
        return income * 0.50;
    }

    public double getWantsBudget() {
        return income * 0.30;
    }

    public double getSavingsBudget() {
        return income * 0.20;
    }
}
