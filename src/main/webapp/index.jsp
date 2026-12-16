<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <title>50/30/20 Budgeting App</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f6f8;
            margin: 0;
            padding: 20px;
        }

        .container {
            max-width: 700px;
            margin: 40px auto;
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 0 10px #ccc;
        }

        h1, h2 {
            text-align: center;
            color: #333;
        }

        label {
            display: block;
            margin-top: 15px;
        }

        input, select {
            width: 100%;
            padding: 10px;
            margin-top: 5px;
            box-sizing: border-box;
        }

        button {
            background-color: #0078d4;
            color: white;
            padding: 12px;
            border: none;
            margin-top: 20px;
            width: 100%;
            cursor: pointer;
            border-radius: 5px;
        }

        button:hover {
            background-color: #005a9e;
        }

        .results {
            background-color: #e8f4ff;
            padding: 15px;
            margin-top: 20px;
            border-radius: 5px;
        }
    </style>
</head>

<body>

<div class="container">

    <h1>50/30/20 Budgeting App</h1>

    <p>
        Welcome! This application helps you manage
        your monthly income using the 50/30/20
        budgeting method.
    </p>

    <h2>Enter Your Information</h2>

    <form action="calculate" method="post">

        <label for="username">Username:</label>
        <input type="text"
               id="username"
               name="username"
               required>

        <label for="income">Monthly Income:</label>
        <input type="number"
               id="income"
               name="income"
               min="0"
               step="0.01"
               required>

        <button type="submit">
            Calculate Budget
        </button>

    </form>

    <div class="results">

        <h2>Budget Summary</h2>

        <p>Needs (50%):</p>
        <p>Wants (30%):</p>
        <p>Savings (20%):</p>

    </div>

    <h2>Add an Expense</h2>

    <form action="addExpense" method="post">

        <label for="description">
            Expense Description:
        </label>

        <input type="text"
               id="description"
               name="description"
               required>

        <label for="amount">
            Expense Amount:
        </label>

        <input type="number"
               id="amount"
               name="amount"
               min="0.01"
               step="0.01"
               required>

        <label for="category">
            Expense Category:
        </label>

        <select id="category" name="category">

            <option value="NEEDS">Needs</option>
            <option value="WANTS">Wants</option>
            <option value="SAVINGS">Savings</option>

        </select>

        <button type="submit">
            Add Expense
        </button>

    </form>

</div>

</body>
</html>
