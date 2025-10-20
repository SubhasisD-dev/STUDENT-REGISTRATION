-- Create the student database
CREATE DATABASE IF NOT EXISTS student_db;

-- Use the student database
USE student_db;

-- Create the students table
CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    gender VARCHAR(10),
    address VARCHAR(200),
    course VARCHAR(100)
);

-- Show confirmation
SHOW DATABASES LIKE 'student_db';