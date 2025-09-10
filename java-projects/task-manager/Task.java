import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Task {
    private String title;
    private String description;
    private String priority;
    private String status;
    private LocalDate dueDate;
    private String category;

    public Task(String title, String description, String priority, String status, LocalDate dueDate, String category) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.dueDate = dueDate;
        this.category = category;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public String getCategory() {
        return category;
    }

    // Setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formattedDate = dueDate != null ? dueDate.format(formatter) : "No due date";
        
        return String.format("Title: %s | Priority: %s | Status: %s | Due: %s | Category: %s",
                           title, priority, status, formattedDate, category);
    }

    public String getDetailedInfo() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formattedDate = dueDate != null ? dueDate.format(formatter) : "No due date";
        
        return String.format(
            "Title: %s\nDescription: %s\nPriority: %s\nStatus: %s\nDue Date: %s\nCategory: %s",
            title, description, priority, status, formattedDate, category
        );
    }
}
