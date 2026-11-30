
# CO-1 Practical Exercise 1 – Bank Account and Money Transfers

## Project Overview

This project focuses on designing an object-oriented Java-based banking application that manages bank accounts, deposits, withdrawals, and fund transfers.

The main objective is to solve common banking problems such as exceeding overdraft limits, allowing withdrawals from frozen accounts, incomplete money transfers, incorrect transaction amounts, and mismatches between account balances and transaction history.

The application uses Object-Oriented Programming principles, encapsulation, validation, and domain modelling to maintain data consistency and enforce banking rules.

## Problem Statement

A retail banking organization wants to develop a Java-based banking application that allows customers to:

- Maintain bank accounts.
- Deposit money.
- Withdraw money.
- Transfer funds between accounts.
- Maintain transaction history.

The system must prevent invalid transactions and ensure that account balances remain consistent with the transaction ledger.

## Key Features

- Account creation and account number validation.
- Deposit and withdrawal operations.
- Overdraft limit validation.
- Account status management.
- Freezing and unfreezing bank accounts.
- Closing bank accounts.
- Money transfers between accounts.
- Transaction validation.
- Ledger entry management.
- Transfer failure handling.
- Prevention of unauthorized balance modifications.
- Maintenance of account balance and transaction history consistency.

## Business Invariants

The application maintains the following business rules:

1. Account balance must never go below the permitted overdraft limit.
2. Every transaction amount must be greater than zero.
3. Frozen accounts cannot be debited.
4. Closed accounts cannot accept deposits or withdrawals and must have zero balance.
5. Account balance must match the transaction ledger.
6. A transfer must either complete on both accounts or be reversed.
7. Ledger entries must never be modified or deleted.

## Main Domain Concepts

### 1. BankAccount
Represents a customer's bank account and manages deposits, withdrawals, account status, balance, and transaction history.

### 2. Money
Represents monetary values using paise to avoid floating-point calculation errors.

### 3. AccountNumber
Represents and validates a bank account number.

### 4. OverdraftLimit
Defines the maximum amount an account is permitted to withdraw beyond its available balance.

### 5. TransactionAmount
Validates transaction amounts and prevents zero or negative transactions.

### 6. LedgerEntry
Maintains an immutable record of account transactions.

### 7. TransferService
Manages fund transfers between accounts and handles transfer failures.

## Account Status

The application supports three account statuses:

- ACTIVE – Normal account operations are allowed.
- FROZEN – Withdrawals and transfers out are restricted.
- CLOSED – No further deposits or withdrawals are allowed.

## Money Transfer Process

The application follows a controlled transfer process:

1. Validate the source account.
2. Validate the destination account.
3. Validate the transaction amount.
4. Debit the source account.
5. Credit the destination account.
6. Record the transaction in both account ledgers.
7. Mark the transfer as completed.

If a transfer fails during execution, the application uses a compensating reversal entry to restore the source account balance.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Encapsulation
- Abstraction
- Enums
- Exception Handling
- Collections Framework
- Domain Modelling

## Project Structure

```text
Practical_Co1/
│
├── CASE STUDY 3/
│   │
│   ├── CODES/
│   │   ├── AccountNumber.java
│   │   ├── AccountStatus.java
│   │   ├── BankAccount.java
│   │   ├── BankException.java
│   │   ├── EntryType.java
│   │   ├── LedgerEntry.java
│   │   ├── Main.java
│   │   ├── Money.java
│   │   ├── OverdraftLimit.java
│   │   ├── TransactionAmount.java
│   │   ├── Transfer.java
│   │   ├── TransferService.java
│   │   └── TransferStatus.java
│   │
│   ├── Case_Study-3(ANSWERS).md
│   └── OUTPUT.png
│
└── README.md
```

## How to Run the Project

### Prerequisites

- Java JDK installed.
- Visual Studio Code or any Java IDE.
- Command Prompt or Terminal.

### Step 1: Open the Project

Open the `CODES` folder in Visual Studio Code.

### Step 2: Compile the Java Files

Open the terminal inside the `CODES` folder and execute:

```bash
javac -d . *.java
```

### Step 3: Run the Application

Execute the following command:

```bash
java casestudy3.Main
```

## Expected Output

The application demonstrates:

- Successful deposits and withdrawals.
- Overdraft limit enforcement.
- Rejection of zero and negative transaction amounts.
- Rejection of withdrawals from frozen accounts.
- Account freezing and unfreezing.
- Account closure validation.
- Successful money transfers.
- Handling of simulated transfer failures.
- Transaction reversal.
- Ledger consistency verification.

Refer to `OUTPUT.png` for the program execution screenshot.

## Learning Outcomes

Through this practical exercise, we learned:

- How to identify business invariants.
- How to differentiate Entities and Value Objects.
- How to implement self-enforcing objects in Java.
- How to use encapsulation to protect account data.
- How to validate financial transactions.
- How to maintain transaction history using ledger entries.
- How to handle failures during money transfers.
- How to maintain consistency between account balances and transaction records.

## Conclusion

This practical exercise demonstrates the importance of Object-Oriented Domain Modelling in developing a reliable banking application.

By implementing validation, encapsulation, overdraft restrictions, immutable ledger entries, and controlled money transfers, the application helps prevent invalid banking operations and maintains consistency in financial transactions.

The project provides practical understanding of designing secure and reliable Java applications using Object-Oriented Programming principles.

