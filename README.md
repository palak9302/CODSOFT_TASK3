# CODSOFT_TASK3 - ATM Interface

Java console-based ATM Interface, built as Task 3 of the CodSoft Java Programming Internship.

## Description

A simple ATM simulation that lets a user withdraw, deposit, and check their account balance. The program is structured using object-oriented principles with a separate `BankAccount` class (holds and manages balance) and an `ATM` class (handles transactions), connected together and driven through a console menu.

## Features

- `BankAccount` class to store and manage account balance
- `ATM` class with `withdraw()`, `deposit()`, and `checkBalance()` methods
- Simple, menu-driven console interface
- Input validation (rejects negative/zero amounts and non-numeric input)
- Withdrawal blocked if balance is insufficient
- Clear success/failure messages after every transaction

## Class Design

| Class | Responsibility |
|---|---|
| `BankAccount` | Stores balance, exposes methods to add/deduct balance |
| `ATM` | Connects to a `BankAccount`, implements withdraw/deposit/checkBalance logic |
| `ATMInterface` | Contains `main()`, handles the console menu and user interaction |

## Tech Stack

- Java (core Java, no external libraries)
- Object-Oriented Programming (encapsulation, class collaboration)
- `java.util.Scanner`

## How to Run

1. Clone the repository:
```bash
git clone https://github.com/palak9302/CODSOFT_TASK3.git
cd CODSOFT_TASK3
```

2. Compile the program:
```bash
javac ATMInterface.java
```

3. Run the program:
```bash
java ATMInterface
```

## Sample Output

```
=====================================
         WELCOME TO JAVA ATM
=====================================

--------- ATM MENU ---------
1. Withdraw
2. Deposit
3. Check Balance
4. Exit
Choose an option (1-4): 3
Your current balance is: Rs. 5000.00

--------- ATM MENU ---------
1. Withdraw
2. Deposit
3. Check Balance
4. Exit
Choose an option (1-4): 1
Enter amount to withdraw: Rs. 1500
Withdrawal successful! You withdrew Rs. 1500.00
Remaining balance: Rs. 3500.00

--------- ATM MENU ---------
1. Withdraw
2. Deposit
3. Check Balance
4. Exit
Choose an option (1-4): 4

Thank you for using Java ATM. Goodbye!
```

## What I Learned

- Structuring a program using multiple collaborating classes (OOP)
- Encapsulating account data with getter/setter-style methods
- Building a menu-driven console application with a loop and `switch`
- Validating user input to prevent invalid transactions

## Internship

This project is part of the **CodSoft Java Programming Internship**.
