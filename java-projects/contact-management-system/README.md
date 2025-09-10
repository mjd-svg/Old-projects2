# Contact Management System

A Java-based command-line application for managing personal and professional contacts with a comprehensive set of features.

## Features

- **Add Contacts**: Store complete contact information including name, phone, email, and address
- **View All Contacts**: Display all stored contacts in a formatted list
- **Search Functionality**: Search contacts by name or phone number
- **Delete Contacts**: Remove contacts from the system
- **User-Friendly Interface**: Simple menu-driven interface with clear navigation

## Project Structure

```
contact-management-system/
├── Main.java          # Application entry point
├── ContactManager.java # Core contact management logic
├── Contact.java       # Contact data model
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

### Main Menu Options:
1. **Add new contact** - Create a new contact with detailed information
2. **View all contacts** - Display all stored contacts
3. **Search contacts** - Find contacts by name or phone number
4. **Delete contact** - Remove a contact from the system
5. **Exit** - Quit the application

### Contact Information:
Each contact stores:
- First Name
- Last Name  
- Phone Number
- Email Address
- Physical Address

## Example Usage

```
=== Contact Management System ===

Main Menu:
1. Add new contact
2. View all contacts
3. Search contacts
4. Delete contact
5. Exit
Choose an option: 1

=== Add New Contact ===
Enter first name: John
Enter last name: Doe
Enter phone number: 555-123-4567
Enter email address: john.doe@email.com
Enter address: 123 Main St, Anytown, CA 12345
Contact added successfully!

Main Menu:
1. Add new contact
2. View all contacts
3. Search contacts
4. Delete contact
5. Exit
Choose an option: 2

=== All Contacts ===
1. John Doe | Phone: 555-123-4567 | Email: john.doe@email.com | Address: 123 Main St, Anytown, CA 12345
```

## Technical Details

- **Data Storage**: Uses ArrayList for in-memory contact storage
- **Search Algorithms**: Case-insensitive search functionality
- **Input Validation**: Basic input handling with error messages
- **Object-Oriented Design**: Clean separation of concerns with Contact and ContactManager classes

## Future Enhancements

- File-based persistence (save/load contacts to/from file)
- Contact editing functionality
- Contact categories/groups
- Duplicate contact detection
- Import/export functionality (CSV, JSON)
- Contact photo support
- Birthday/anniversary tracking
- Advanced search filters
- Contact backup/restore
- Multiple address books
- Contact sharing functionality
- Integration with email/phone services

## Requirements

- Java Development Kit (JDK) 8 or higher
- Basic command-line interface knowledge

## Learning Objectives

This project demonstrates:
- Java object-oriented programming
- ArrayList data structure usage
- User input handling
- Menu-driven interface design
- Search algorithm implementation
- String manipulation and formatting
- Error handling basics
