# dcit201-assignment1-java-22443409
- **Name:** Michael Asomani Quaning
- **Student ID:** 22443409
- **Repository:** https://github.com/Mumbl-ez/dcit201-assignment1-java-22443409

## How to Run Each Question

From the repository root folder, run the commands for each question in your terminal:

- **Q1 (Encapsulation):**
  cd q1-encapsulation
  javac *.java
  java WalletTest
- **Q2 (Inheritance):**
  cd q2-inheritance
  javac *.java
  java VehicleTest
- **Q3 (Polymorphism):**
  cd q3-polymorphism
  javac *.java
  java PayrollTest
- **Q4 (Abstraction):**
  cd q4-abstraction
  javac *.java
  java NotificationTest


## Question 1: Encapsulation

### Output
```text
=== Testing MoMoWallet ===
Valid deposit (6000.0): true
Invalid deposit (-100.0): false
Withdraw with wrong PIN: false
Successful withdraw (1000.0): true
Transfer to Kwame (500.0): true
Withdraw more than balance (wallet2, 1000.0): false
Withdraw breaking daily limit (wallet1, 4000.0): false
Change PIN (wrong old PIN): false
Change PIN (valid): true
Withdraw with new PIN (100.0): true
Caught invalid phone number: Phone number must be 10 digits starting with 0.

=== Final Wallet States ===
Riss Mensah (024****567): GHS 4400.00 | Transactions: 4
Tobias Boateng (055****543): GHS 500.00 | Transactions: 1
'''

### Answer
There is no `setBalance()` because external code could change the balance directly and skip checks like positive amounts, PIN verification, the daily limit, and transaction counting.

There is no `getPin()` because the PIN is a secret and should not be readable from outside the class.

If `balance` were `public`, any code could change it to a negative or fake amount, or take money out without checking the PIN, daily limit, or recording the transaction.
