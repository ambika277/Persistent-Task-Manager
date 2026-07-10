# Persistent Task Manager

A simple Java console-based **Persistent Task Manager** that allows users to manage their daily tasks efficiently. Unlike a basic task manager, this application stores tasks in a file, ensuring that they remain available even after the program is closed and restarted.

## Features

- Add new tasks
- View all saved tasks
- Mark tasks as completed
- Delete tasks
- Automatically save tasks to a file
- Load existing tasks when the application starts
- Menu-driven console interface

## Technologies Used

- Java
- File Handling (FileReader, FileWriter, BufferedReader, BufferedWriter)
- Collections Framework (ArrayList)
- Scanner Class
- Object-Oriented Programming (OOP)

## Project Structure

```
Persistent-Task-Manager/
│── Task.java
│── TaskManager.java
│── tasks.txt
│── README.md
```

## Prerequisites

- Java JDK 8 or later
- VS Code

## How to Run

1. Clone the repository:

```bash
git clone https://github.com/ambika277/Persistent-Task-Manager.git
```

2. Navigate to the project folder:

```bash
cd Persistent-Task-Manager
```

3. Compile the Java files:

```bash
javac *.java
```

4. Run the application:

```bash
java TaskManager
```

## Sample Menu

```
===== Persistent Task Manager =====

1. Add Task
2. View Tasks
3. Mark Task as Completed
4. Delete Task
5. Save Tasks
6. Exit

Enter your choice:
```

## Sample Output

```
===== Persistent Task Manager =====

1. Add Task
2. View Tasks
3. Mark Task as Completed
4. Delete Task
5. Exit

Enter your choice: 1

Enter task: Complete Java Assignment
Task added successfully!

Enter your choice: 2

1. [ ] Complete Java Assignment
```

## Concepts Used

- Object-Oriented Programming (OOP)
- Java Collections (ArrayList)
- File Handling
- Exception Handling
- Scanner Class
- Loops and Conditional Statements

## Future Enhancements

- Add task priorities (High, Medium, Low)
- Set due dates and reminders
- Search tasks by keyword
- Edit existing tasks
- Sort tasks by priority or due date
- GUI version using Java Swing or JavaFX
- Database integration using MySQL or SQLite

## Author

**Ambika Yadav**

GitHub: https://github.com/ambika277
