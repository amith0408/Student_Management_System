-- 1. Create the database (This fixes your "Unknown database" error)
CREATE DATABASE IF NOT EXISTS SmartStudentDB;

-- 2. Use the database
USE SmartStudentDB;

-- 3. Create the students table
CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    roll_no VARCHAR(20) UNIQUE NOT NULL,
    department VARCHAR(50),
    email VARCHAR(100),
    phone VARCHAR(15),
    marks DOUBLE
);

-- 4. (Optional) Add a test record to see if the GUI works
INSERT INTO students (name, roll_no, department, email, phone, marks)
VALUES ('Amith', '101', 'CSE', 'amith@gmail.com', '9556657280', 100.0);

-- Verify the data
SELECT * FROM students;