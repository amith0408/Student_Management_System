# 🚀 SmartStudent: Student Management System

**SmartStudent** is a robust, Java-based desktop application designed for educational administrators. It leverages **JDBC** and **MySQL** to perform full CRUD (Create, Read, Update, Delete) operations, ensuring efficient student data management.

---

## ✨ Features
- 🔐 **Secure Admin Login:** Restrict access with static credential validation.
- 📋 **CRUD Operations:** - Add new student records.
    - View all registered students in a formatted table.
    - Delete records via Roll Number.
- 🔍 **Search Functionality:** Quickly find students by specific criteria.
- 📊 **Statistics Module:** View total student counts and performance metrics (High/Low/Avg marks).
- 💾 **Persistence:** Full integration with MySQL database via JDBC.

---

## 🏗️ Project Architecture
The project follows the **DAO (Data Access Object) Design Pattern** to separate database logic from the user interface.



- **Main.java:** Entry point & Authentication logic.
- **UI.java:** Handles user interaction and console/GUI menus.
- **StudentDAO.java:** Manages SQL queries (Insert, Select, Delete).
- **Student.java:** Model class representing the student entity.
- **DatabaseConnection.java:** Singleton-style utility for JDBC connectivity.

---

## 🛠️ Tech Stack
- **Language:** Java (JDK 8+)
- **Database:** MySQL
- **Driver:** MySQL Connector/J
- **Version Control:** Git

---
