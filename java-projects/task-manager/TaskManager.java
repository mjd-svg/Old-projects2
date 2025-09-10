import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class TaskManager {
    private List<Task> tasks;
    private Scanner scanner;

    public TaskManager() {
        tasks = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public void addTask() {
        System.out.println("\n=== Add New Task ===");
        
        System.out.print("Enter task title: ");
        String title = scanner.nextLine();
        
        System.out.print("Enter task description: ");
        String description = scanner.nextLine();
        
        System.out.print("Enter priority (High/Medium/Low): ");
        String priority = scanner.nextLine();
        
        System.out.print("Enter status (Pending/In Progress/Completed): ");
        String status = scanner.nextLine();
        
        LocalDate dueDate = null;
        while (dueDate == null) {
            System.out.print("Enter due date (YYYY-MM-DD) or press enter for no due date: ");
            String dateInput = scanner.nextLine();
            
            if (dateInput.isEmpty()) {
                break;
            }
            
            try {
                dueDate = LocalDate.parse(dateInput);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD format.");
            }
        }
        
        System.out.print("Enter category: ");
        String category = scanner.nextLine();
        
        Task task = new Task(title, description, priority, status, dueDate, category);
        tasks.add(task);
        
        System.out.println("Task added successfully!");
    }

    public void viewAllTasks() {
        System.out.println("\n=== All Tasks ===");
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }
        
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    public void viewTaskDetails() {
        System.out.println("\n=== View Task Details ===");
        viewAllTasks();
        
        if (tasks.isEmpty()) {
            return;
        }
        
        System.out.print("Enter the number of the task to view details: ");
        int index = Integer.parseInt(scanner.nextLine()) - 1;
        
        if (index >= 0 && index < tasks.size()) {
            System.out.println("\n" + tasks.get(index).getDetailedInfo());
        } else {
            System.out.println("Invalid task number.");
        }
    }

    public void updateTask() {
        System.out.println("\n=== Update Task ===");
        viewAllTasks();
        
        if (tasks.isEmpty()) {
            return;
        }
        
        System.out.print("Enter the number of the task to update: ");
        int index = Integer.parseInt(scanner.nextLine()) - 1;
        
        if (index >= 0 && index < tasks.size()) {
            Task task = tasks.get(index);
            
            System.out.println("Current task details:");
            System.out.println(task.getDetailedInfo());
            
            System.out.println("\nEnter new values (press enter to keep current value):");
            
            System.out.print("New title: ");
            String newTitle = scanner.nextLine();
            if (!newTitle.isEmpty()) {
                task.setTitle(newTitle);
            }
            
            System.out.print("New description: ");
            String newDescription = scanner.nextLine();
            if (!newDescription.isEmpty()) {
                task.setDescription(newDescription);
            }
            
            System.out.print("New priority (High/Medium/Low): ");
            String newPriority = scanner.nextLine();
            if (!newPriority.isEmpty()) {
                task.setPriority(newPriority);
            }
            
            System.out.print("New status (Pending/In Progress/Completed): ");
            String newStatus = scanner.nextLine();
            if (!newStatus.isEmpty()) {
                task.setStatus(newStatus);
            }
            
            System.out.print("New due date (YYYY-MM-DD): ");
            String newDateInput = scanner.nextLine();
            if (!newDateInput.isEmpty()) {
                try {
                    LocalDate newDueDate = LocalDate.parse(newDateInput);
                    task.setDueDate(newDueDate);
                } catch (DateTimeParseException e) {
                    System.out.println("Invalid date format. Due date not updated.");
                }
            }
            
            System.out.print("New category: ");
            String newCategory = scanner.nextLine();
            if (!newCategory.isEmpty()) {
                task.setCategory(newCategory);
            }
            
            System.out.println("Task updated successfully!");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    public void deleteTask() {
        System.out.println("\n=== Delete Task ===");
        viewAllTasks();
        
        if (tasks.isEmpty()) {
            return;
        }
        
        System.out.print("Enter the number of the task to delete: ");
        int index = Integer.parseInt(scanner.nextLine()) - 1;
        
        if (index >= 0 && index < tasks.size()) {
            Task removedTask = tasks.remove(index);
            System.out.println("Task deleted: " + removedTask.getTitle());
        } else {
            System.out.println("Invalid task number.");
        }
    }

    public void searchTasks() {
        System.out.println("\n=== Search Tasks ===");
        System.out.println("1. Search by title");
        System.out.println("2. Search by category");
        System.out.println("3. Search by priority");
        System.out.println("4. Search by status");
        System.out.print("Choose search option: ");
        
        int option = Integer.parseInt(scanner.nextLine());
        
        switch (option) {
            case 1:
                searchByTitle();
                break;
            case 2:
                searchByCategory();
                break;
            case 3:
                searchByPriority();
                break;
            case 4:
                searchByStatus();
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    private void searchByTitle() {
        System.out.print("Enter title to search: ");
        String searchTerm = scanner.nextLine().toLowerCase();
        
        List<Task> results = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getTitle().toLowerCase().contains(searchTerm)) {
                results.add(task);
            }
        }
        
        displaySearchResults(results, "title");
    }

    private void searchByCategory() {
        System.out.print("Enter category to search: ");
        String searchTerm = scanner.nextLine().toLowerCase();
        
        List<Task> results = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getCategory().toLowerCase().contains(searchTerm)) {
                results.add(task);
            }
        }
        
        displaySearchResults(results, "category");
    }

    private void searchByPriority() {
        System.out.print("Enter priority to search (High/Medium/Low): ");
        String searchTerm = scanner.nextLine();
        
        List<Task> results = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getPriority().equalsIgnoreCase(searchTerm)) {
                results.add(task);
            }
        }
        
        displaySearchResults(results, "priority");
    }

    private void searchByStatus() {
        System.out.print("Enter status to search (Pending/In Progress/Completed): ");
        String searchTerm = scanner.nextLine();
        
        List<Task> results = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getStatus().equalsIgnoreCase(searchTerm)) {
                results.add(task);
            }
        }
        
        displaySearchResults(results, "status");
    }

    private void displaySearchResults(List<Task> results, String searchType) {
        System.out.println("\n=== Search Results (" + searchType + ") ===");
        if (results.isEmpty()) {
            System.out.println("No tasks found matching your search.");
            return;
        }
        
        for (int i = 0; i < results.size(); i++) {
            System.out.println((i + 1) + ". " + results.get(i));
        }
    }

    public void run() {
        System.out.println("=== Task Management System ===");
        
        while (true) {
            System.out.println("\nMain Menu:");
            System.out.println("1. Add new task");
            System.out.println("2. View all tasks");
            System.out.println("3. View task details");
            System.out.println("4. Update task");
            System.out.println("5. Delete task");
            System.out.println("6. Search tasks");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");
            
            int choice = Integer.parseInt(scanner.nextLine());
            
            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    viewAllTasks();
                    break;
                case 3:
                    viewTaskDetails();
                    break;
                case 4:
                    updateTask();
                    break;
                case 5:
                    deleteTask();
                    break;
                case 6:
                    searchTasks();
                    break;
                case 7:
                    System.out.println("Thank you for using Task Management System!");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}
