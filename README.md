# 🏢 Project 14 | Employee DB CRUD | Java + Oracle 11g |

> **Day 14 of 102 Java Projects Challenge - Tier 2 Started!**

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk)
![Oracle](https://img.shields.io/badge/Oracle-11g-red?style=for-the-badge&logo=oracle)
![JDBC](https://img.shields.io/badge/JDBC-Connected-success?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-Build-blue?style=for-the-badge&logo=apachemaven)
![CRUD](https://img.shields.io/badge/CRUD-Full_Operations-brightgreen?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Completed-brightgreen?style=for-the-badge)

A complete, console-based **Employee Management System** built with **Core Java and Oracle 11g XE**. Demonstrates Enterprise-level skills in Full CRUD, JDBC, PreparedStatement, DAO Pattern, and Oracle Constraints.

This is **UPGRADE from Project 13** - Now with **UPDATE + SEARCH** operations implemented!

### ✨ Live Demo

**Demo 1 - Oracle SQL*Plus - Table & Data Proof**
Table `employees` with PRIMARY KEY, UNIQUE, CHECK, DEFAULT SYSDATE + Sequence `emp_seq` starting from 1001

![Demo 1 - Oracle SQLPlus](screenshots/demo1.png)

**Demo 2 - Java Console Output - Full CRUD Proof**
Flow: Show All (4 Employees) -> Add New Employee -> Update Salary to 10 LPA -> Delete Employee -> Search by ID -> Exit

![Demo 2 - Java Console Output](screenshots/demo2.png)

### 🚀 Key Features

| Feature | Description | SQL Used |
|---------|-------------|----------|
| **View All Employees** | Fetch all employees from Oracle DB | `SELECT * FROM employees ORDER BY id` |
| **Add Employee** | Insert new employee with auto ID | `INSERT VALUES (emp_seq.NEXTVAL, ?, ?, ?, ?)` |
| **Update Employee** | Update employee details by ID | `UPDATE employees SET ... WHERE id=?` |
| **Delete Employee** | Remove employee by ID | `DELETE FROM employees WHERE id=?` |
| **Search Employee** | Find single employee by ID | `SELECT * FROM employees WHERE id=?` |
| **Safe Queries** | Prevents SQL Injection | `PreparedStatement` |
| **Persistent Storage** | All data stored permanently in Oracle 11g XE | `COMMIT` |

### 🛠 Tech Stack & Tools

- **Language:** Java 21 (Compatible with Java 8+ - Classic switch-case)
- **Database:** Oracle Database 11g Express Edition (XE)
- **Connectivity:** JDBC with `ojdbc11-23.3.0.23.09` Driver
- **Architecture:** DAO Pattern + Service Layer
- **Build Tool:** Apache Maven
- **IDE:** IntelliJ IDEA
- **Version Control:** Git & GitHub
- **SQL Features:** PRIMARY KEY, UNIQUE, CHECK (salary > 0), DEFAULT SYSDATE, SEQUENCE

### 📂 Project Structure
