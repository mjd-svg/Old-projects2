public class TestContactManager {
    public static void main(String[] args) {
        System.out.println("Testing Contact Management System...");
        
        // Test basic functionality
        ContactManager manager = new ContactManager();
        
        // Test adding a contact programmatically
        try {
            // Create a test contact
            Contact testContact = new Contact("John", "Doe", "+1234567890", "john.doe@example.com", "123 Main St");
            manager.contacts.add(testContact);
            
            System.out.println("Test contact added successfully!");
            System.out.println("Contact: " + testContact);
            
            // Test viewing contacts
            System.out.println("\n=== Viewing Contacts ===");
            manager.viewAllContacts();
            
            // Test saving contacts
            manager.saveContacts();
            System.out.println("Contacts saved successfully!");
            
            System.out.println("\nTest completed successfully!");
            
        } catch (Exception e) {
            System.out.println("Error during test: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
