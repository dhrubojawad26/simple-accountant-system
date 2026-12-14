<p align="center">
  <img src="https://img.shields.io/badge/Daffodil%20International%20University-0A3D91?style=for-the-badge" alt="DIU">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Concepts-OOP-2E8B57?style=for-the-badge" alt="OOP">
  <img src="https://img.shields.io/badge/GUI-Swing-blue?style=for-the-badge" alt="Swing">
</p>

<h1 align="center">Simple Accountant System</h1>

<p align="center">
  A beginner-friendly Java OOP project with a small Swing GUI.<br>
  Built at Daffodil International University.
</p>

## Features
- Create Savings and Current accounts
- Deposit and withdraw money
- View all accounts

## OOP Concepts Used
- **Encapsulation:** private fields in `Account`, accessed through methods
- **Inheritance:** `SavingsAccount` and `CurrentAccount` extend `Account`
- **Abstraction:** `Account` is an abstract class with abstract methods
- **Polymorphism:** each account type has its own `withdraw()` rule

## Account Rules
- **Savings:** must keep a minimum balance of 500
- **Current:** overdraft allowed down to -1000

## How to Run
1. Open the project in Eclipse.
2. Run `main.java` as a Java Application.

## Author
**Zuvin Zawad**<br>
ID: 252-35-052
