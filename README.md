# Banking-System
A console-based Banking Management System developed using Java, JDBC, and MySQL. This project demonstrates how Java applications interact with relational databases to perform basic banking operations in a structured and secure manner.
MySQL Database Description
This project uses MySQL as the relational database to store and manage banking data.
The database ensures persistent storage of account details and supports real-time operations such as account creation, deposits, withdrawals, and balance inquiries through JDBC.
Database Details
Database Name: bankdb
Table Name: accounts
Primary Key: acc_no (Auto Increment)
Table Structure
Column Name
Data Type
Description
acc_no
INT
Unique account number (auto-generated)
name
VARCHAR(100)
Account holder name
balance
DOUBLE
Current account balance
Database Role in the Project
Stores all bank account records
Maintains updated account balances
Supports CRUD operations via JDBC
Ensures data consistency using primary key constraints
SQL Schema
Copy code
Sql
CREATE DATABASE bankdb;
USE bankdb;

CREATE TABLE accounts (
    acc_no INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    balance DOUBLE
);
Data Integrity
AUTO_INCREMENT ensures unique account numbers
PRIMARY KEY enforces uniqueness and fast lookup
Balance validation is handled at the application level
