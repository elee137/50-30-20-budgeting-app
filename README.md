# 50-30-20 Budgeting App

## Project Description

The 50-30-20 Budgeting App is a Java-based web application
designed to help users manage their monthly income.

The application follows the 50/30/20 budgeting method:

- 50% of income goes toward Needs.
- 30% of income goes toward Wants.
- 20% of income goes toward Savings.

Users can calculate their budgets, record expenses,
monitor spending, and save their financial information.

The application was developed using Java, Maven,
Jakarta Servlets, JSP, and Apache Tomcat.

## Features

### 1. Budget Calculations

Users enter their username and monthly income.

The application automatically calculates:

- Needs: 50%
- Wants: 30%
- Savings: 20%

Example using $3,000 monthly income:

- Needs: $1,500
- Wants: $900
- Savings: $600

### 2. Expense Tracking

Users can record expenses by entering:

- Expense description
- Expense amount
- Expense category

Supported categories:

- Needs
- Wants
- Savings

### 3. Budget Monitoring

The application displays:

- Total budget for each category
- Total amount spent
- Remaining balance
- Number of recorded expenses

### 4. Saving User Information

The application automatically saves user information
and expenses using Java Properties files.

Each username has a separate file.

Example:

data/Ethan.properties

### 5. Loading Saved Information

Returning users can enter their usernames to
retrieve previously saved budgets and expenses.

### 6. Multiple Users

Different usernames have separate saved information.

For example, Ethan and Alex can maintain
independent budgets and expense records.

### 7. Refresh Protection

The application uses the Post/Redirect/Get pattern
to prevent normal browser refreshes from
submitting duplicate expenses.

## Java Classes

### User.java

Stores user information, including:

- Username
- Monthly income

### Budget.java

Calculates budget allocations using the
50/30/20 budgeting method.

### Expense.java

Represents an individual expense.

Stores:

- Description
- Amount
- Category

### BudgetManager.java

Manages recorded expenses and calculates:

- Total spending
- Remaining balances
- Number of expenses

### DataManager.java

Handles saving and loading user information.

Uses Java Properties files for persistent storage.

### Savable.java

Defines the saving and loading operations
implemented by DataManager.

### BudgetServlet.java

Processes website requests.

Handles:

- Budget calculations
- Adding expenses
- User sessions
- Saving and loading
- Redirecting after form submissions

### Main.java

Provides the application's Java entry point
for its console-based functionality.

## Object-Oriented Programming Concepts

### Encapsulation

Classes organize related information and behavior.

Getter methods provide access to stored information.

### Classes and Objects

The application uses classes such as User,
Budget, Expense, and BudgetManager.

Objects are created to represent users,
budgets, and expenses.

### Interfaces

The Savable interface defines methods
for saving and loading information.

DataManager implements this interface.

### Collections

BudgetManager manages multiple expenses
using a collection.

### Exception Handling

The application uses exception handling
to respond to invalid input and file errors.

## Technologies Used

- Java
- Maven
- Jakarta Servlets
- JavaServer Pages (JSP)
- Apache Tomcat 10.1
- HTML
- CSS
- GitHub Codespaces

## How to Build

Open the project in GitHub Codespaces.

Make sure Java and Maven are available.

Run:

```bash
mvn clean package
```

After a successful build, Maven creates
a WAR file inside the target directory.

## How to Run

1. Start Apache Tomcat 10.1.
2. Build the application using Maven.
3. Copy the generated WAR file into
   Tomcat's webapps directory.
4. Allow Tomcat to deploy the application.
5. Open the deployed application using
   the forwarded Tomcat port in GitHub Codespaces.

Example deployment command:

```bash
cp target/*.war apache-tomcat-10.1.52/webapps*
```

The exact Tomcat directory d*pends on
the installed version.

#* How to Use

1. Open the budgeting*website.
2. Enter a username.
3. E*ter monthly income.
4. Click Calcu*ate Budget.
5. Review the budget a*locations.
6. Enter an expense des*ription.
7. Enter an expense amoun*.
8. Select the expense category.
*. Click Add Expense.
10. Review up*ated spending totals.
11. Return u*ing the same username
    to load *aved information.

## Testing

The*following functionality was tested*

- Maven build completed successf*lly.
- Website deployed using Apac*e Tomcat.
- Budget percentages cal*ulated correctly.
- Expenses added*successfully.
- Remaining balances*updated correctly.
- User informat*on saved.
- Returning-user informa*ion loaded.
- Different usernames *aintained separate expenses.
- Ref*eshing did not duplicate expenses.*
### Example Test

Username: Ethan*
Monthly Income: $3,000

Expected *llocations:

- Needs: $1,500
- Wan*s: $900
- Savings: $600

Recorded *xpenses:

- Groceries: $200 (Needs*
- Video Games: $50 (Wants)

Expec*ed remaining balances:

- Needs: $*,300
- Wants: $850
- Savings: $600*
## Future Improvements

Possible*future improvements include:

- Us*r authentication
- Database storag*
- Monthly spending reports
- Expe*se editing and*deletion
- Budget charts
- Improve* mobile interface*
## Conclusion

The 50-*0-20 Budgeting App demonstrates
*ava programming, object-oriented d*sign,
file handling, collections, *xception handling,
and web*application*development.

The application help* users organize their
income, moni*or spending, and maintain
separate*saved budgeting information.