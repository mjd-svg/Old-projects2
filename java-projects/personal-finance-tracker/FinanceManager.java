import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FinanceManager {
    private List<Transaction> transactions;
    private Scanner scanner;

    public FinanceManager() {
        transactions = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public void addIncome() {
        System.out.println("\n=== Add Income ===");
        
        System.out.print("Enter income amount: ");
        double amount = Double.parseDouble(scanner.nextLine());
        
        System.out.print("Enter income description: ");
        String description = scanner.nextLine();
        
        System.out.print("Enter income category: ");
        String category = scanner.nextLine();
        
        Transaction income = new Transaction(amount, description, category, "income");
        transactions.add(income);
        
        System.out.println("Income added successfully!");
    }

    public void addExpense() {
        System.out.println("\n=== Add Expense ===");
        
        System.out.print("Enter expense amount: ");
        double amount = Double.parseDouble(scanner.nextLine());
        
        System.out.print("Enter expense description: ");
        String description = scanner.nextLine();
        
        System.out.print("Enter expense category: ");
        String category = scanner.nextLine();
        
        Transaction expense = new Transaction(amount, description, category, "expense");
        transactions.add(expense);
        
        System.out.println("Expense added successfully!");
    }

    public void viewTransactions() {
        System.out.println("\n=== All Transactions ===");
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        
        double totalIncome = 0;
        double totalExpense = 0;
        
        for (int i = 0; i < transactions.size(); i++) {
            Transaction transaction = transactions.get(i);
            System.out.println((i + 1) + ". " + transaction);
            
            if (transaction.getType().equals("income")) {
                totalIncome += transaction.getAmount();
            } else {
                totalExpense += transaction.getAmount();
            }
        }
        
        System.out.println("\nSummary:");
        System.out.println("Total Income: $" + String.format("%.2f", totalIncome));
        System.out.println("Total Expense: $" + String.format("%.2f", totalExpense));
        System.out.println("Net Balance: $" + String.format("%.2f", (totalIncome - totalExpense)));
    }

    public void viewBalance() {
        double totalIncome = 0;
        double totalExpense = 0;
        
        for (Transaction transaction : transactions) {
            if (transaction.getType().equals("income")) {
                totalIncome += transaction.getAmount();
            } else {
                totalExpense += transaction.getAmount();
            }
        }
        
        System.out.println("\n=== Current Balance ===");
        System.out.println("Total Income: $" + String.format("%.2f", totalIncome));
        System.out.println("Total Expense: $" + String.format("%.2f", totalExpense));
        System.out.println("Net Balance: $" + String.format("%.2f", (totalIncome - totalExpense)));
    }

    public void run() {
        System.out.println("=== Personal Finance Tracker ===");
        
        while (true) {
            System.out.println("\nMain Menu:");
            System.out.println("1. Add income");
            System.out.println("2. Add expense");
            System.out.println("3. View all transactions");
            System.out.println("4. View current balance");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            
            int choice = Integer.parseInt(scanner.nextLine());
            
            switch (choice) {
                case 1:
                    addIncome();
                    break;
                case 2:
                    addExpense();
                    break;
                case 3:
                    viewTransactions();
                    break;
                case 4:
                    viewBalance();
                    break;
                case 5:
                    System.out.println("Thank you for using Personal Finance Tracker!");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}
