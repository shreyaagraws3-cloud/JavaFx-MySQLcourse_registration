# Course Registration System

A JavaFX and MySQL-based desktop application that allows students to manage course registrations through an interactive graphical interface. The system supports student lookup, course enrollment, course withdrawal, and timetable generation while enforcing registration constraints.

## Features

* Search students by ID
* View student details (ID, name, email)
* Register students for courses
* Drop registered courses
* Generate student timetables
* Prevent duplicate registrations
* Maximum 4 courses per student
* Maximum 3 students per course
* Dynamic course retrieval from MySQL
* User-friendly JavaFX interface

## Technologies

* Java 17
* JavaFX
* MySQL
* JDBC
* DAO Pattern
* IntelliJ IDEA

## Project Structure

```text
src/
├── gui/
├── dao/
├── model/
└── DatabaseConnection.java

course_registration.sql
README.md
```

## Database Setup

1. Create a MySQL database:

```sql
CREATE DATABASE course_registration;
```

2. Import the provided SQL file:

```text
course_registration.sql
```

3. Update the database credentials in `DatabaseConnection.java`:

```java
private static final String URL = "jdbc:mysql://localhost:3306/course_registration";
private static final String USER = "root";
private static final String PASSWORD = "YOUR_PASSWORD";
```

## Running the Application

1. Clone the repository.
2. Configure JavaFX in your IDE.
3. Set up the MySQL database.
4. Update database credentials.
5. Run `MainGUI.java`.

## Learning Outcomes

This project demonstrates:

* Object-Oriented Programming (OOP)
* JavaFX GUI Development
* MySQL Database Integration
* JDBC Connectivity
* DAO Design Pattern
* Exception Handling and Input Validation

## Author

**Shreya**
BSc Computer Science
