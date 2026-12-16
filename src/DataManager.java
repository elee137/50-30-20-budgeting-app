import java.io.*;
import java.util.Properties;

public class DataManager implements Savable {

    private User user;
    private BudgetManager budgetManager;

    public DataManager(User user, BudgetManager budgetManager) {
        this.user = user;
        this.budgetManager = budgetManager;
    }

    @Override
    public void save() {
        try {
            File folder = new File("data");

            if (!folder.exists() && !folder.mkdirs()) {
                throw new IOException("Cannot create data folder.");
            }

            String username = user.getUsername();

            if (username == null ||
                    !username.matches("[a-zA-Z0-9_-]+")) {
                throw new IllegalArgumentException(
                        "Username must contain only letters, numbers, underscores, or hyphens.");
            }

            File file = new File(folder, username + ".properties");

            Properties properties = new Properties();

            properties.setProperty(
                    "username", user.getUsername());

            properties.setProperty(
                    "income", String.valueOf(user.getMonthlyIncome()));

            int count = 0;

            for (Expense expense : budgetManager.getExpenses()) {

                properties.setProperty(
                        "expense." + count + ".description",
                        expense.getDescription());

                properties.setProperty(
                        "expense." + count + ".amount",
                        String.valueOf(expense.getAmount()));

                properties.setProperty(
                        "expense." + count + ".category",
                        expense.getCategory().name());

                count++;
            }

            properties.setProperty(
                    "expenseCount", String.valueOf(count));

            try (FileOutputStream output = new FileOutputStream(file)) {
                properties.store(output, "Budgeting App User Data");
            }

            System.out.println("User data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    @Override
    public void load() {
        try {
            String username = user.getUsername();

            if (username == null ||
                    !username.matches("[a-zA-Z0-9_-]+")) {
                throw new IllegalArgumentException("Invalid username.");
            }

            File file = new File("data", username + ".properties");

            if (!file.exists()) {
                System.out.println("No saved data found.");
                return;
            }

            Properties properties = new Properties();

            try (FileInputStream input = new FileInputStream(file)) {
                properties.load(input);
            }

            double income = Double.parseDouble(
                    properties.getProperty("income"));

            User loadedUser = new User(username, income);
            BudgetManager loadedManager = new BudgetManager();

            int count = Integer.parseInt(
                    properties.getProperty("expenseCount", "0"));

            for (int i = 0; i < count; i++) {

                String description = properties.getProperty(
                        "expense." + i + ".description");

                double amount = Double.parseDouble(
                        properties.getProperty(
                                "expense." + i + ".amount"));

                ExpenseCategory category = ExpenseCategory.valueOf(
                        properties.getProperty(
                                "expense." + i + ".category"));

                loadedManager.addExpense(
                        new Expense(description, amount, category));
            }

            user = loadedUser;
            budgetManager = loadedManager;

            System.out.println("User data loaded successfully!");

        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }

    public User getUser() {
        return user;
    }

    public BudgetManager getBudgetManager() {
        return budgetManager;
    }
}
