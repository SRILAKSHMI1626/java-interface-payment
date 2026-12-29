# Java Interface – Payment System

## 📌 Project Overview
This is a Core Java application that demonstrates how **Interfaces** and **Polymorphism** work in Object-Oriented Programming (OOP) using a real-world payment system. Different payment methods (`CreditCard`, `UPI`, and `cash`) implement a common `Payment` interface.

## 🚀 Features
- Defines a common `Payment` interface for payment processing.
- Supports multiple payment methods:
  - **Credit Card** (`CreditCard.java`)
  - **UPI** (`UPI.java`)
  - **Cash** (`cash.java`)
- Executes payment operations through `PaymentMain.java`.

## 🛠️ Technologies Used
- **Java** (Core Java)
- **Object-Oriented Programming (OOP)**
- **Eclipse IDE**

## 📂 Project Structure
```text
java-interface-payment/
│
├── Payment.java        # Common payment interface
├── CreditCard.java     # Credit Card implementation
├── UPI.java            # UPI implementation
├── cash.java           # Cash implementation
└── PaymentMain.java    # Main class to run the application
