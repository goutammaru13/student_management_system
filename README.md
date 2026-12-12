# Employee Management System (Java)

A beginner-friendly, menu-driven Employee Management System built with **Core Java**. It demonstrates object-oriented programming, collections, input validation, exception handling, sorting, searching, and file handling.

## Features
- Add, view, search, update, and delete employee records
- Prevent duplicate employee IDs
- Validate names, departments, email addresses, and salaries
- Sort employees by name
- Save records automatically to a local CSV file
- Load saved records when the application starts
- No database or third-party library required

## Tech stack
- Java 17+
- Maven
- Core Java: OOP, ArrayList, Streams, exceptions, and file I/O

## Run the project

### Option 1: Run with an IDE
1. Install JDK 17 or later.
2. Open this folder in IntelliJ IDEA, Eclipse, or VS Code.
3. Import it as a Maven project.
4. Run `com.goutam.ems.Main`.

### Option 2: Run from terminal
From the project directory:

```bash
mvn clean package
java -cp target/classes com.goutam.ems.Main
```

If Maven is not installed, compile directly:

```bash
javac -d out src/main/java/com/goutam/ems/*.java
java -cp out com.goutam.ems.Main
```

## Data storage
The application creates `data/employees.csv` in the working directory the first time a record is saved. Keep this file if you want to retain your records.

## Project structure

```text
EmployeeManagementSystem/
├── src/main/java/com/goutam/ems/
│   ├── Main.java
│   ├── Employee.java
│   └── EmployeeService.java
├── pom.xml
├── .gitignore
└── README.md
```

## Concepts demonstrated
- Encapsulation through private fields and getters
- Separation of concerns with model, service, and application classes
- CRUD operations using `ArrayList`
- Searching and sorting with Java Streams and comparators
- Persistent storage using `BufferedReader` and `BufferedWriter`
- Defensive input validation and exception handling

## Possible future enhancements
- Add a graphical interface using JavaFX
- Connect MySQL using JDBC
- Add login and role-based access
- Build a REST API using Spring Boot

## Author
Goutam Maru
