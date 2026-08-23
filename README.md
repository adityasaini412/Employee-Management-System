# Employee Management System

A desktop-based **Employee Management System** developed using **Java Swing, JDBC, and MySQL**. The application provides a simple interface for managing employee records and performing basic CRUD operations.

## Features

* 🔐 User Login Authentication
* 👤 Add New Employee
* 📋 View Employee Details
* ✏️ Update Employee Information
* 🗑️ Remove Employee
* 🖥️ Desktop GUI using Java Swing
* 🗄️ MySQL Database Integration
* 🔌 JDBC-based Database Connectivity
* ✅ Basic Input Validation
* 🖼️ User-friendly graphical interface



## Screenshots

### Employee Management System Home Page

![Employee Management System Home Page](./Screenshots/Employee%20Management%20System%20Home%20Page%20.png)

### Login Page

![Login Page](./Screenshots/login%20page.png)

### Main Home Screen

![Main Home Screen](./Screenshots/main%20home%20screen.png)

### Employee Add Screen

![Employee Add Screen](./Screenshots/Employee%20add%20Screen%20.png)

### Removal Details

![Removal Details](./Screenshots/Removal%20details%20.png)

### Print Data

![Print Data](./Screenshots/Print%20Data.png)

### Employee Data

![Employee Data](./Screenshots/Employee%20Data.png)



## Technologies Used

| Technology            | Purpose                      |
| --------------------- | ---------------------------- |
| Java                  | Core application development |
| Java Swing            | Graphical User Interface     |
| JDBC                  | Database connectivity        |
| MySQL                 | Data storage                 |
| MySQL Connector/J     | JDBC Driver                  |
| NetBeans / Apache Ant | Project structure and build  |

## Project Structure

```text
Employee-Management-System/
│
├── lib/
│   └── mysql-connector-j-8.0.28.jar
│
├── nbproject/
│   ├── project.properties
│   ├── project.xml
│   └── build-impl.xml
│
├── src/
│   ├── employee/
│   │   └── management/
│   │       └── system/
│   │           ├── AddEmployee.java
│   │           ├── Conn.java
│   │           ├── EmployeeManagementSystem.java
│   │           ├── Home.java
│   │           ├── Login.java
│   │           ├── RemoveEmployee.java
│   │           ├── Splash.java
│   │           ├── UpdateEmployee.java
│   │           └── ViewEmployee.java
│   │
│   └── icons/
│
├── build.xml
├── manifest.mf
├── .gitignore
├── config.example.properties
└── README.md
```

## Database

The project uses MySQL with the following database:

```sql
CREATE DATABASE employeemanagementsystem;
```

The application uses two main tables:

```text
employeemanagementsystem
│
├── login
└── employee
```

### Login Table

Stores application login credentials.

### Employee Table

Stores employee information such as:

* Employee ID
* Name
* Father's Name
* Date of Birth
* Salary
* Address
* Phone
* Email
* Education
* Designation
* Aadhaar Number

## Database Configuration

Create a local `config.properties` file in the project root:

```properties
db.url=jdbc:mysql://localhost:3306/employeemanagementsystem
db.username=root
db.password=YOUR_MYSQL_PASSWORD
```

> **Note:** `config.properties` is intentionally excluded from GitHub using `.gitignore` so that database credentials are not exposed.

For other users, copy the provided example configuration:

```text
config.example.properties
        ↓
config.properties
```

and enter their local MySQL credentials.

## How to Run

### 1. Install Requirements

Make sure the following are installed:

* Java JDK
* MySQL Server
* MySQL Workbench
* MySQL Connector/J

### 2. Create Database

Open MySQL Workbench and run:

```sql
CREATE DATABASE employeemanagementsystem;
```

Then create the required `login` and `employee` tables according to the project schema.

### 3. Configure Database

Create `config.properties` and enter your MySQL credentials:

```properties
db.url=jdbc:mysql://localhost:3306/employeemanagementsystem
db.username=root
db.password=YOUR_MYSQL_PASSWORD
```

### 4. Add MySQL Connector

Make sure the MySQL Connector/J JAR is available in:

```text
lib/mysql-connector-j-8.0.28.jar
```

### 5. Run the Application

Run:

```text
EmployeeManagementSystem.java
```

The application starts with the splash screen and then opens the login interface.

## Default Login

For the sample database:

```text
Username: admin
Password: admin123
```

> Change the default credentials in your local database before using the application in a real environment.

## Application Flow

```text
Splash Screen
      ↓
Login
      ↓
Home Dashboard
      ↓
┌──────────────┬──────────────┬──────────────┬──────────────┐
│ Add Employee │ View Employee│Update Employee│Remove Employee│
└──────────────┴──────────────┴──────────────┴──────────────┘
      ↓
    MySQL Database
```

## CRUD Operations

The system supports the four major database operations:

```text
Create  → Add Employee
Read    → View Employee
Update  → Update Employee
Delete  → Remove Employee
```

## Future Improvements

The project can be extended with:

* Search and filter functionality
* Employee statistics dashboard
* PreparedStatement-based database operations
* Password hashing
* Role-based authentication
* Better form validation
* Employee profile management
* Export employee data to PDF/Excel
* Improved UI/UX
* DAO and Service layer architecture

## Learning Outcomes

This project demonstrates practical understanding of:

* Java Object-Oriented Programming
* Java Swing GUI development
* JDBC connectivity
* MySQL database management
* CRUD operations
* Exception handling
* Git and GitHub
* Basic desktop application architecture

## Author

**Aditya Kumar Saini**

GitHub: [@adityasaini412](https://github.com/adityasaini412)

---

⭐ If you find this project useful, feel free to star the repository.
