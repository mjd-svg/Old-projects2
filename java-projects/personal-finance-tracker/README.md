# Personal Finance Tracker

A Java-based command-line application for tracking personal income and expenses.

## Features

- **Add Income**: Record income transactions with amount, description, and category
- **Add Expense**: Record expense transactions with amount, description, and category
- **View Transactions**: Display all transactions with timestamps
- **View Balance**: Show current financial summary (total income, total expense, net balance)
- **Transaction History**: Maintains complete transaction history with timestamps

## Project Structure

```
personal-finance-tracker/
├── Main.java          # Application entry point
├── FinanceManager.java # Core application logic
├── Transaction.java    # Transaction data model
└── README.md          # This documentation file
```

## How to Run

1. **Compile the application**:
   ```bash
   javac *.java
   ```

2. **Run the application**:
   ```bash
   java Main
   ```

## Usage

1. **Main Menu Options**:
   - **1. Add income**: Enter income details (amount, description, category)
   - **2. Add expense**: Enter expense details (amount, description, category)
   - **3. View all transactions**: Display complete transaction history
   - **4. View current balance**: Show financial summary
   - **5. Exit**: Quit the application

2. **Transaction Format**:
   - Income: `+ $amount - description (category) [timestamp]`
   - Expense: `- $amount - description (category) [timestamp]`

## Example Usage

```
=== Personal Finance Tracker ===

Main Menu:
1. Add income
2. Add expense
3. View all transactions
4. View current balance
5. Exit
Choose an option: 1

=== Add Income ===
Enter income amount: 1000
Enter income description: Salary
Enter income category: Work
Income added successfully!

Main Menu:
1. Add income
2. Add expense
3. View all transactions
4. View current balance
5. Exit
Choose an option: 2

=== Add Expense ===
Enter expense amount: 50
Enter expense description: Groceries
Enter expense category: Food
Expense added successfully!

Main Menu:
1. Add income
2. Add expense
3. View all transactions
4. View current balance
5. Exit
Choose an option: 3

=== All Transactions ===
1. + $1000.00 - Salary (Work) [2024-01-15 10:30:45]
2. - $50.00 - Groceries (Food) [2024-01-15 10:31:20]

Summary:
Total Income: $1000.00
Total Expense: $50.00
Net Balance: $950.00
```

## Technical Details

- **Data Storage**: Uses in-memory storage (ArrayList) for transactions
- **Timestamps**: Automatically records transaction timestamps using LocalDateTime
- **Currency Formatting**: Properly formats currency amounts to 2 decimal places
- **Error Handling**: Basic input validation for numeric values

## Future Enhancements

- File-based persistence for transactions
- Data export functionality (CSV/JSON)
- Budget tracking and alerts
- Category-based spending analysis
- Graphical user interface (GUI)
