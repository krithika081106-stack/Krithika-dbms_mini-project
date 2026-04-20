A Java-based School Management System with both Console and Swing GUI interfaces. This project uses JDBC with MySQL to manage school operations like students, teachers, and marks.
📌 Features
🔹 Console Application
View Students
View Teachers
View Marks
Add Student
Update Student Marks
Delete Student
🔹 GUI Application (Swing)
Tab-based interface:
Students
Teachers
Marks
All Data
Perform CRUD operations:
Add
Update
Delete
Load Data
User-friendly dialog input using JOptionPane
🛠️ Technologies Used
Java (Core + Swing)
JDBC (Java Database Connectivity)
MySQL Database
AWT & Swing for GUI
🗄️ Database Setup
Create Database
CREATE DATABASE school;
USE school;
Create Tables
Student Table
CREATE TABLE student (
student_id VARCHAR(10) PRIMARY KEY,
student_name VARCHAR(50),
class VARCHAR(20)
);
Teacher Table
CREATE TABLE teacher (
teacher_id VARCHAR(10) PRIMARY KEY,
teacher_name VARCHAR(50),
subject VARCHAR(50)
);
Marks Table
CREATE TABLE marks (
student_id VARCHAR(10),
subject VARCHAR(50),
marks INT,
PRIMARY KEY(student_id, subject)
);
⚙️ Configuration
Update your database credentials in both files:
static final String DB_URL = "jdbc:mysql://localhost:3306/school?useSSL=false&serverTimezone=UTC";
static final String USER = "root";
static final String PASS = "dbms";
▶️ How to Run
Compile
javac Schoolmanagement.java
javac FullCRUDSchoolGUI.java
Run Console Version
java schoolmanagement.Schoolmanagement
Run GUI Version
java FullCRUDSchoolGUI
💡 Key Concepts Used
JDBC Connection
PreparedStatement
ResultSet Handling
Swing Components (JFrame, JTable, JButton)
Event Handling
MVC-like structure
🚀 Future Enhancements
Login Authentication System
Attendance Management
Fee Management
Search & Filter Options
Reports & Analytics
👩‍💻 Author
Krithika.T
