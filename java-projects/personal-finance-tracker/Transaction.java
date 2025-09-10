import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private double amount;
    private String description;
    private String category;
    private String type; // "income" or "expense"
    private LocalDateTime timestamp;

    public Transaction(double amount, String description, String category, String type) {
        this.amount = amount;
        this.description = description;
        this.category = category;
        this.type = type;
        this.timestamp = LocalDateTime.now();
    }

    // Getters
    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public String getType() {
        return type;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getFormattedTimestamp() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return timestamp.format(formatter);
    }

    @Override
    public String toString() {
        String sign = type.equals("income") ? "+" : "-";
        return String.format("%s $%.2f - %s (%s) [%s]", 
                            sign, amount, description, category, getFormattedTimestamp());
    }
}
