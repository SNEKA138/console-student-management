# Console Student Management System

A Java console-based Student Management System built using JDBC and MySQL.

## Features
- Add Student
- View All Students
- Search Student by ID
- Update Student Details
- Delete Student
- Export student data to Excel-compatible CSV

## Tech Stack
- Java
- JDBC
- MySQL 8
- CSV (Excel export)

## Database Setup
```sql
CREATE DATABASE student_db;
USE student_db;

CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(50),
    age INT,
    course VARCHAR(50)
);
