# Student Management System (Java)

A console-based Java project demonstrating methods, method overloading, parameter passing,
scope, Java Collections Framework, exception handling, and file I/O.

## Features
- Add, list, search, update, and delete student records
- `ArrayList` stores ordered student records
- `HashMap` supports fast lookup by student ID
- `HashSet` stores unique department names
- Custom `StudentNotFoundException`
- `try-catch`, `throw`, and `throws`
- Reads records from and saves records to `students.txt`
- Input validation for IDs, numbers, empty names, and CGPA (0–10)

## Requirements
- JDK 17 or later recommended
- VS Code with Extension Pack for Java, Eclipse, or IntelliJ IDEA

## Run in VS Code / terminal
Open a terminal in this project folder and run:

```bash
javac *.java
java StudentManagementSystem
```

The program creates/updates `students.txt` in the current working directory when records are saved.
Use menu option `0` to save and exit.

## Demo program
To run the focused methods/collections/exceptions example:

```bash
javac *.java
java MethodsCollectionsExceptionsDemo
```

## Project structure
- `Student.java` — student model and validation
- `StudentService.java` — CRUD logic and collections
- `StudentFileManager.java` — file read/write
- `StudentNotFoundException.java` — custom checked exception
- `StudentManagementSystem.java` — menu-driven application
- `MethodsCollectionsExceptionsDemo.java` — method overloading and collections demo

## Concepts demonstrated
- Methods, parameters, return values, overloading, local and instance scope
- `ArrayList`, `HashMap`, `HashSet`
- `try`, `catch`, `throw`, `throws`
- `BufferedReader`, `BufferedWriter`, `Files`, try-with-resources

## Notes
This is an educational console application. Test all menu operations locally before submission.
The output examples in the documentation are illustrative; capture your own terminal screenshots.
