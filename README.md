# Simple Accountant System
<p align="center">
  <img src="images/diu.png" alt="Daffodil International University" height="90">
  &nbsp;&nbsp;&nbsp;
  <img src="images/java.png" alt="Java" height="90">
  &nbsp;&nbsp;&nbsp;
  <img src="images/oop.png" alt="OOP" height="90">
</p>

<h1 align="center">Simple Accountant System</h1>

<p align="center">
  A beginner-friendly Java OOP project with a Swing GUI.<br>
  Built at Daffodil International University.
</p>

A beginner-friendly Java project with a small Swing GUI. It lets you create
Savings and Current accounts, deposit, withdraw, and view all accounts.

## OOP Concepts Used
- **Encapsulation:** private fields in `Account`, accessed through methods
- **Inheritance:** `SavingsAccount` and `CurrentAccount` extend `Account`
- **Abstraction:** `Account` is an abstract class with abstract methods
- **Polymorphism:** each account type has its own `withdraw()` rule

## Account Rules
- Savings: must keep a minimum balance of 500
- Current: overdraft allowed down to -1000

## How to Run
Open the project in Eclipse and run `main.java`.

## Author
Zuvin Zawad
ID : 252-35-052
