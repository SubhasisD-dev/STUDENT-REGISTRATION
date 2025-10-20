# Student Registration Form Application

This is a Java Swing-based application that allows users to enter student details, validate inputs, and store them in a MySQL database.

## Prerequisites

1. Java 8 or higher installed
2. MySQL server installed and running

## Database Setup

I've created a setup script that will automatically create the required database and table. Simply run:

```
java -cp ".;lib/*" TestDatabaseConnection
```

This will:
- Create a database named `student_db`
- Create a table named `students` with the proper schema
- Verify that the connection works correctly

## Connection Details

The application uses the following credentials to connect to MySQL:
- Host: localhost
- Port: 3306
- Database: student_db
- Username: root
- Password: 1amGOINGTOBEKINGOFPIRATES!

## How to Run

### Option 1: Using the Batch File (Windows)
Double-click on `compile_and_run.bat` to compile and run the application.

### Option 2: Manual Compilation and Execution
1. Open Command Prompt or Terminal in this directory
2. Compile the Java file:
   ```
   javac -cp ".;lib/*" StudentRegistrationForm.java
   ```
3. Run the application:
   ```
   java -cp ".;lib/*" StudentRegistrationForm
   ```

## Features

- GUI form for entering student information
- Input validation for all fields
- Gender selection using radio buttons
- Course selection from a dropdown menu
- Data stored in MySQL database
- View all registered students functionality
- Clear form button to reset all fields

## Database Schema

The application automatically creates the following table:

```sql
CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    gender VARCHAR(10),
    address VARCHAR(200),
    course VARCHAR(100)
);
```

