import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.*;
import java.nio.file.*;

public class ContactManager {
    private List<Contact> contacts;
    private Scanner scanner;
    private static final String DATA_FILE = "contacts.dat";

    public ContactManager() {
        contacts = new ArrayList<>();
        scanner = new Scanner(System.in);
        loadContacts();
    }

    public void addContact() {
        System.out.println("\n=== Add New Contact ===");
        
        try {
            System.out.print("Enter first name: ");
            String firstName = scanner.nextLine();
            
            System.out.print("Enter last name: ");
            String lastName = scanner.nextLine();
            
            System.out.print("Enter phone number: ");
            String phoneNumber = scanner.nextLine();
            
            System.out.print("Enter email address: ");
            String email = scanner.nextLine();
            
            System.out.print("Enter address: ");
            String address = scanner.nextLine();
            
            Contact contact = new Contact(firstName, lastName, phoneNumber, email, address);
            contacts.add(contact);
            
            System.out.println("Contact added successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Please try again with valid input.");
        }
    }

    public void viewAllContacts() {
        System.out.println("\n=== All Contacts ===");
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
            return;
        }
        
        for (int i = 0; i < contacts.size(); i++) {
            System.out.println((i + 1) + ". " + contacts.get(i));
        }
    }

    public void searchContacts() {
        System.out.println("\n=== Search Contacts ===");
        System.out.println("1. Search by name");
        System.out.println("2. Search by phone number");
        System.out.print("Choose search option: ");
        
        int option = Integer.parseInt(scanner.nextLine());
        
        switch (option) {
            case 1:
                searchByName();
                break;
            case 2:
                searchByPhone();
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    private void searchByName() {
        System.out.print("Enter name to search: ");
        String searchTerm = scanner.nextLine().toLowerCase();
        
        List<Contact> results = new ArrayList<>();
        for (Contact contact : contacts) {
            if (contact.getFullName().toLowerCase().contains(searchTerm)) {
                results.add(contact);
            }
        }
        
        displaySearchResults(results, "name");
    }

    private void searchByPhone() {
        System.out.print("Enter phone number to search: ");
        String searchTerm = scanner.nextLine();
        
        List<Contact> results = new ArrayList<>();
        for (Contact contact : contacts) {
            if (contact.getPhoneNumber().contains(searchTerm)) {
                results.add(contact);
            }
        }
        
        displaySearchResults(results, "phone number");
    }

    private void displaySearchResults(List<Contact> results, String searchType) {
        System.out.println("\n=== Search Results (" + searchType + ") ===");
        if (results.isEmpty()) {
            System.out.println("No contacts found matching your search.");
            return;
        }
        
        for (int i = 0; i < results.size(); i++) {
            System.out.println((i + 1) + ". " + results.get(i));
        }
    }

    public void deleteContact() {
        System.out.println("\n=== Delete Contact ===");
        viewAllContacts();
        
        if (contacts.isEmpty()) {
            return;
        }
        
        System.out.print("Enter the number of the contact to delete: ");
        int index = Integer.parseInt(scanner.nextLine()) - 1;
        
        if (index >= 0 && index < contacts.size()) {
            Contact removedContact = contacts.remove(index);
            System.out.println("Contact deleted: " + removedContact.getFullName());
        } else {
            System.out.println("Invalid contact number.");
        }
    }

    public void run() {
        System.out.println("=== Contact Management System ===");
        
        while (true) {
            System.out.println("\nMain Menu:");
            System.out.println("1. Add new contact");
            System.out.println("2. View all contacts");
            System.out.println("3. Search contacts");
            System.out.println("4. Delete contact");
            System.out.println("5. Save and Exit");
            System.out.print("Choose an option: ");
            
            int choice = Integer.parseInt(scanner.nextLine());
            
            switch (choice) {
                case 1:
                    addContact();
                    break;
                case 2:
                    viewAllContacts();
                    break;
                case 3:
                    searchContacts();
                    break;
                case 4:
                    deleteContact();
                    break;
                case 5:
                    saveContacts();
                    System.out.println("Contacts saved. Thank you for using Contact Management System!");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void loadContacts() {
        try {
            if (Files.exists(Paths.get(DATA_FILE))) {
                try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
                    contacts = (List<Contact>) ois.readObject();
                    System.out.println("Loaded " + contacts.size() + " contacts from file.");
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("No existing contacts found or error loading contacts. Starting fresh.");
        }
    }

    private void saveContacts() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(contacts);
            System.out.println("Contacts saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving contacts: " + e.getMessage());
        }
    }
}
