# Task Management System

A comprehensive Java-based command-line application for managing tasks with advanced features including priority tracking, due dates, categories, and detailed search capabilities.

## Features

- **Task Creation**: Create tasks with title, description, priority, status, due date, and category
- **Task Management**: View, update, and delete tasks with full CRUD operations
- **Detailed Task View**: View complete task information including descriptions
- **Advanced Search**: Search tasks by title, category, priority, or status
- **Date Handling**: Support for due dates with proper date validation
- **Task Categories**: Organize tasks into categories for better management
- **Priority Levels**: High, Medium, Low priority system for task organization
- **Status Tracking**: Track task progress (Pending, In Progress, Completed)

## Project Structure

```
task-manager/
├── Main.java          # Application entry point
├── TaskManager.java   # Core task management logic
├── Task.java         # Task data model with comprehensive attributes
└── README.md         # This documentation file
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
1. **Add new task** - Create a new task with detailed information
2. **View all tasks** - Display all tasks in summary format
3. **View task details** - View complete information for a specific task
4. **Update task** - Modify existing task information
5. **Delete task** - Remove a task from the system
6. **Search tasks** - Find tasks using various search criteria
7. **Exit** - Quit the application

### Task Information:
Each task stores:
- **Title**: Short description of the task
- **Description**: Detailed explanation of the task
- **Priority**: High, Medium, or Low priority level
- **Status**: Pending, In Progress, or Completed
- **Due Date**: Optional target completion date (YYYY-MM-DD format)
- **Category**: Organizational category for grouping tasks

## Example Usage

```
=== Task Management System ===

Main Menu:
1. Add new task
2. View all tasks
3. View task details
4. Update task
5. Delete task
6. Search tasks
7. Exit
Choose an option: 1

=== Add New Task ===
Enter task title: Complete project documentation
Enter task description: Write comprehensive documentation for the new feature
Enter priority (High/Medium/Low): High
Enter status (Pending/In Progress/Completed): In Progress
Enter due date (YYYY-MM-DD) or press enter for no due date: 2024-01-15
Enter category: Documentation
Task added successfully!

Main Menu:
1. Add new task
2. View all tasks
3. View task details
4. Update task
5. Delete task
6. Search tasks
7. Exit
Choose an option: 2

=== All Tasks ===
1. Title: Complete project documentation | Priority: High | Status: In Progress | Due: 2024-01-15 | Category: Documentation
```

## Technical Details

- **Data Storage**: Uses ArrayList for in-memory task storage
- **Date Handling**: Java 8+ LocalDate with proper parsing and formatting
- **Input Validation**: Comprehensive input validation with error handling
- **Search Algorithms**: Multiple search criteria with case-insensitive matching
- **Object-Oriented Design**: Clean separation with Task and TaskManager classes
- **User Interface**: Intuitive menu-driven interface with clear navigation

## Future Enhancements

- File-based persistence (save/load tasks to/from file)
- Task reminders and notifications
- Task dependencies and relationships
- Recurring tasks
- Task templates
- Advanced filtering and sorting
- Task export functionality (CSV, JSON)
- Task sharing and collaboration features
- Task time tracking
- Task attachments and notes
- Calendar integration
- Mobile app companion
- Web interface
- Database integration
- User authentication
- Task analytics and reporting

## Requirements

- Java Development Kit (JDK) 8 or higher
- Basic command-line interface knowledge

## Learning Objectives

This project demonstrates:
- Advanced Java object-oriented programming
- ArrayList data structure usage
- Date and time handling with LocalDate
- Comprehensive input validation
- Multiple search algorithm implementations
- String manipulation and formatting
- Error handling and user feedback
- Menu-driven interface design
- Task management system design patterns
