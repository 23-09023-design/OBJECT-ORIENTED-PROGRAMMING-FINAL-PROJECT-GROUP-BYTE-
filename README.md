# Booth Food Stall POS System
### Java-Based Point-of-Sale System for Food Stall Transactions

A Java-based console application designed to manage food stall transactions, including employee login, product selection, order management, discounts, payment processing, receipt generation, and daily sales monitoring.

## 1. Project Title

**Booth Food Stall POS System**

Developed by: **BYTE**

Course: Object-Oriented Programming (OOP 101)  
Section: IT-2104

## 2. Project Description

The Booth Food Stall POS System is a Java-based application developed to simplify and manage food stall transactions.

The system allows employees to log in, display available products, create customer orders, calculate discounts, process payments, generate receipts, and monitor daily sales.

It supports different payment methods, including Cash, GCash, and Card (Debit or Credit). It also provides a 20% discount option for qualified PWD and Senior Citizen customers.

The application uses Object-Oriented Programming (OOP) principles to organize its classes and functionalities, making the system structured, reusable, and easier to maintain.

## 3. Problem Being Addressed

Managing food stall transactions manually can result in incorrect calculations, disorganized orders, and difficulties in tracking daily sales.

Manual computation of product prices, discounts, and payments may also lead to errors, especially when handling multiple customer transactions.

The Booth Food Stall POS System addresses these problems by providing a centralized application that automates basic ordering, payment calculations, receipt generation, and sales recording.

## 4. Project Objectives

The main objective of this project is to develop a Java-based POS system that helps manage and organize food stall transactions efficiently.

Specifically, the project aims to:

- Provide an employee login system.
- Display available products and their prices.
- Allow employees to create, view, and remove customer orders.
- Calculate order subtotals and total amounts automatically.
- Apply a 20% discount for PWD and Senior Citizen customers.
- Support Cash, GCash, and Card payment methods.
- Generate receipts after successful transactions.
- Save completed transactions in a sales record file.
- Display daily sales reports.

## 5. Target Users

The system is intended for the following users:

**Food Stall Employees** – Can use the system to manage customer orders, process payments, and generate receipts.

**Food Stall Owners or Administrators** – Can monitor completed transactions and review daily sales reports.

## 6. Main Features

The system provides the following features:

1. **Employee Login** – Requires an employee ID and password before accessing the system, with a maximum of three login attempts.

2. **Product Menu** – Displays available food products categorized into burgers, side items, and beverages.

3. **Add Order** – Allows employees to select products, enter quantities, and add customer customizations.

4. **View Current Order** – Displays the selected products, quantities, subtotals, and total amount.

5. **Remove Order Item** – Allows employees to remove selected items from the current order.

6. **Discount Application** – Automatically calculates a 20% discount for PWD or Senior Citizen customers.

7. **Payment Processing** – Supports three payment methods:
   - Cash
   - GCash
   - Card (Debit or Credit)

8. **Payment Validation** – Checks payment details and verifies whether the payment is successful before completing checkout.

9. **Receipt Generation** – Generates a receipt containing the transaction number, employee ID, date, time, ordered items, discount, and payment details.

10. **Sales Record** – Saves completed transactions in a local text file named `sales.txt`.

11. **Daily Sales Report** – Displays the number of transactions and total revenue recorded for the current day.

12. **Input Validation** – Prevents invalid inputs and handles errors to maintain proper program execution.

## 7. Technologies Used

The following technologies and tools are used in developing the application:

- **Programming Language:** Java
- **Development Environment:** Visual Studio Code
- **Data Structures:** ArrayList
- **File Handling:** FileWriter and BufferedReader
- **Data Storage:** Local text file (sales.txt)
- **Date and Time:** Java Date and Time API
- **Development Approach:** Object-Oriented Programming (OOP)
- **Version Control:** Git and GitHub

## 8. Team Members and Roles

**Team Name:** BYTE  
**Section:** IT-2104

ANTIOLA, MATTHEW O.
AYTONA, KIMBERLYN C.
GUERRA KENNETH LWARENCE M.
SISCAR, JACOB EPHRAIM R.

## 9. OOP Concepts Demonstrated

The project demonstrates the four fundamental principles of Object-Oriented Programming:

### A. Abstraction
Abstract classes such as `Product` and `Payment` define common structures and required methods. Their child classes provide the actual implementations.

### B. Encapsulation
Private attributes protect the information stored in each class. Getter methods provide controlled access to the data, while constructors initialize object information.

### C. Inheritance
Child classes inherit common properties and methods from their parent classes using the `extends` keyword.

Examples:
- `Burger`, `SideItem`, and `Beverage` extend `Product`.
- `CashPayment`, `GCashPayment`, and `CardPayment` extend `Payment`.

### D. Polymorphism
A parent class reference can hold different child class objects. For example, a `Payment` reference can handle Cash, GCash, and Card payment objects. Each child class executes its own overridden methods.

### Other Java Concepts Used

**Classes and Objects** – Represent different components of the POS system, such as products, orders, payments, and receipts.

**Exception Handling** – Uses try-catch statements to handle invalid inputs and file-related errors.

**ArrayList** – Stores products and order items in a manageable collection.

**File Handling** – Saves completed transactions and retrieves sales records from a local text file.

## 10. Project Contributors

The Booth Food Stall POS System was developed by the members of **BYTE** as their final project for Object-Oriented Programming.

**Team Name:** BYTE  
**Project:** Booth Food Stall POS System  
**Course:** Object-Oriented Programming (OOP 101)  
**Section:** IT-2104  
**Academic Year:** 2026–2027  
**Semester:** 1st Semester

### GitHub Repository

Repository Name: Booth Food Stall POS System

Repository Link: https://github.com/23-09023-design/OBJECT-ORIENTED-PROGRAMMING-FINAL-PROJECT-GROUP-BYTE-

Developed by BYTE.

---

*This project is an academic requirement for Object-Oriented Programming (OOP 101).*  
*All rights reserved to the project developers.*
