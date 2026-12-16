import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet({"/calculate", "/addExpense"})
public class BudgetServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession();

        String action = request.getServletPath();

        try {

            if ("/calculate".equals(action)) {

                String username =
                        request.getParameter("username");

                if (username == null ||
                        !username.matches("[a-zA-Z0-9_-]+")) {

                    throw new IllegalArgumentException(
                            "Enter a valid username.");
                }

                double income = Double.parseDouble(
                        request.getParameter("income"));

                if (!Double.isFinite(income) || income < 0) {

                    throw new IllegalArgumentException(
                            "Income must be non-negative.");
                }

                User user = new User(username, income);

                BudgetManager manager = new BudgetManager();

                DataManager dataManager =
                        new DataManager(user, manager);

                // Load previously saved information
                dataManager.load();

                user = dataManager.getUser();
                manager = dataManager.getBudgetManager();

                // Save new users
                dataManager.save();

                session.setAttribute("user", user);
                session.setAttribute("manager", manager);

            } else if ("/addExpense".equals(action)) {

                User user =
                        (User) session.getAttribute("user");

                BudgetManager manager =
                        (BudgetManager) session.getAttribute("manager");

                if (user == null || manager == null) {

                    throw new IllegalArgumentException(
                            "Please calculate your budget first.");
                }

                String description =
                        request.getParameter("description");

                if (description == null ||
                        description.trim().isEmpty()) {

                    throw new IllegalArgumentException(
                            "Enter an expense description.");
                }

                double amount = Double.parseDouble(
                        request.getParameter("amount"));

                if (!Double.isFinite(amount) || amount <= 0) {

                    throw new IllegalArgumentException(
                            "Expense amount must be greater than zero.");
                }

                ExpenseCategory category =
                        ExpenseCategory.valueOf(
                                request.getParameter("category"));

                Expense expense = new Expense(
                        description, amount, category);

                manager.addExpense(expense);

                // Save expenses automatically
                DataManager dataManager =
                        new DataManager(user, manager);

                dataManager.save();
            }

        } catch (IllegalArgumentException e) {

            session.setAttribute(
                    "errorMessage", e.getMessage());
        }

        // Redirect instead of forwarding POST
        response.sendRedirect(
                request.getContextPath() + "/calculate");
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session != null) {

            String errorMessage =
                    (String) session.getAttribute("errorMessage");

            if (errorMessage != null) {

                request.setAttribute("error", errorMessage);

                session.removeAttribute("errorMessage");
            }

            User user =
                    (User) session.getAttribute("user");

            BudgetManager manager =
                    (BudgetManager) session.getAttribute("manager");

            if (user != null && manager != null) {

                Budget budget =
                        new Budget(user.getMonthlyIncome());

                // User information
                request.setAttribute(
                        "username", user.getUsername());

                request.setAttribute(
                        "income", user.getMonthlyIncome());

                // Budget allocations
                request.setAttribute(
                        "needsBudget", budget.getNeedsBudget());

                request.setAttribute(
                        "wantsBudget", budget.getWantsBudget());

                request.setAttribute(
                        "savingsBudget", budget.getSavingsBudget());

                // Spending totals
                request.setAttribute(
                        "needsSpent",
                        manager.getTotalSpent(
                                ExpenseCategory.NEEDS));

                request.setAttribute(
                        "wantsSpent",
                        manager.getTotalSpent(
                                ExpenseCategory.WANTS));

                request.setAttribute(
                        "savingsSpent",
                        manager.getTotalSpent(
                                ExpenseCategory.SAVINGS));

                // Remaining balances
                request.setAttribute(
                        "needsRemaining",
                        manager.getRemainingBudget(
                                ExpenseCategory.NEEDS, budget));

                request.setAttribute(
                        "wantsRemaining",
                        manager.getRemainingBudget(
                                ExpenseCategory.WANTS, budget));

                request.setAttribute(
                        "savingsRemaining",
                        manager.getRemainingBudget(
                                ExpenseCategory.SAVINGS, budget));

                // Number of expenses
                request.setAttribute(
                        "expenseCount",
                        manager.getExpenses().size());

                request.setAttribute("user", user);
                request.setAttribute("budget", budget);
                request.setAttribute("manager", manager);
            }
        }

        request.getRequestDispatcher("/index.jsp")
                .forward(request, response);
    }
}