# Task 2 – Student Management System

A simple menu-driven Java program to manage student records in the terminal. Built as part of the AlfidoTech Internship.

## Features

- Add a student
- View all students
- Search for a student by ID
- Update name, age and marks
- Delete a student
- Calculate average marks
- Rejects duplicate IDs when adding
- Rejects an age of 0 or less, and marks outside 0 to 100

## Project Structure

| File | Purpose |
| `Person.java` | Abstract parent class with name and age |
| `Student.java` | Child class with student ID and marks |
| `StudentManager.java` | Add, view, search, update, delete and average |
| `Main.java` | Shows the menu and reads the choice |

## OOP Concepts Used

- **Class and Object:** `Student` objects hold each record
- **Inheritance:** `Student extends Person`
- **Abstraction:** `Person` declares the abstract method `displayDetails()`
- **Polymorphism:** `Student` overrides `displayDetails()`
- **Encapsulation:** private fields with getters and setters

## Requirements

- Java Development Kit (JDK)
- Visual Studio Code or any code editor

## How to Run

Open a terminal in the project folder and run:

```bash
javac *.java
java Main
```

## Menu

```
==============================
 STUDENT MANAGEMENT SYSTEM
==============================
1. Add Student
2. View Students
3. Search Student
4. Update Student
5. Delete Student
6. Calculate Average
7. Exit
Enter Choice:



## Future Improvements

- Save records to a file or database
- Handle invalid input

## Author

**Srinidhi M**
GitHub: [srinidhi1647](https://github.com/srinidhi1647)
