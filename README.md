# Employee Management System — repaired edition

## What was fixed

- Removed the unavailable `JCalendar` and `rs2xml` dependencies. The date of birth now uses a normal text field, and the employee table is built with standard Swing.
- Added the missing `EmployeeManagementSystem` application entry point referenced by the NetBeans project.
- Replaced the splash screen's infinite blocking loop with a Swing timer so the Continue button works.
- Added basic required-field, email, and 10-digit phone validation when an employee is added.
- Updated the NetBeans configuration so it no longer refers to the previous developer's `E:` drive or user folder.

## Requirements

- JDK 17 or newer.
- MySQL Server.
- MySQL Connector/J 8.0.28 (or a compatible Connector/J 8.x release) **only to run against MySQL**. Place it at `lib/mysql-connector-j-8.0.28.jar`, or adjust the one path in `nbproject/project.properties`.

## Database setup

Create the database and tables, then update the connection details in `src/employee/management/system/Conn.java` if your MySQL username or password differs.

```sql
CREATE DATABASE employeemanagementsystem;
USE employeemanagementsystem;

CREATE TABLE login (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(255) NOT NULL
);

CREATE TABLE employee (
    name VARCHAR(100),
    fname VARCHAR(100),
    dob VARCHAR(20),
    salary VARCHAR(30),
    address VARCHAR(255),
    phone VARCHAR(15),
    email VARCHAR(120),
    education VARCHAR(100),
    designation VARCHAR(100),
    aadhar VARCHAR(20),
    empId VARCHAR(20) PRIMARY KEY
);

INSERT INTO login (username, password) VALUES ('admin', 'change-me');
```

## Run

Open the project folder in NetBeans and run `EmployeeManagementSystem`, or compile the Java sources with JDK 17 and include the MySQL Connector/J JAR on the runtime classpath.

## Suggested next upgrade

Move database credentials out of `Conn.java` into a local configuration file, then replace SQL string concatenation with `PreparedStatement`. This is the most valuable next step for preventing password leaks and SQL injection.
