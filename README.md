# Student Management System

A console-based Student Management System built using Java. This project helps users manage student records through a menu-driven interface.

## Features

- Add new students
- Display all student records
- Search students by roll number
- Search students by name
- Update student details
- Delete student records
- Calculate class average
- Find topper and lowest scorer
- Sort students by marks
- Sort students by roll number
- Count total students
- Automatically calculate student grades
- Input validation and duplicate roll number checking
- Save and load student records using file handling

## Technologies Used

- Java
- ArrayList
- Scanner
- File Handling
- Object-Oriented Programming (OOP)

## Project Structure

```text
StudentManagementSystem/
│
├── Main.java
├── Student.java
├── students.txt
└── README.md
```

Note: `students.txt` is generated automatically when student data is saved.

## How to Run

1. Install Java JDK.
2. Open the project folder in VS Code.
3. Open the terminal.
4. Compile the Java files:

```bash
javac Main.java Student.java
```

5. Run the project:

```bash
java Main
```

## Data Storage

Student records are stored in `students.txt` using file handling. Previously saved records are loaded automatically when the program starts.

## Project Purpose

This project was created to practice Java programming concepts, including classes, objects, ArrayList, methods, loops, conditional statements, input validation, and file handling.

## 📸 Project Screenshots

### Main Menu
![Main Menu](Screenshots/main-menu.png)

### Display All Students
![Display Students](Screenshots/display-student.png)

### Topper Details
![Topper Result](Screenshots/topper-result.png)
