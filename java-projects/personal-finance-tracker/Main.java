public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the Personal Finance Tracker!");
        System.out.println("This application helps you track your income and expenses.");
        
        FinanceManager manager = new FinanceManager();
        manager.run();
    }
}
