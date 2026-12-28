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
```

### Answer
There is no `setBalance()` because external code could change the balance directly and skip checks like positive amounts, PIN verification, the daily limit, and transaction counting.

There is no `getPin()` because the PIN is a secret and should not be readable from outside the class.

If `balance` were `public`, any code could change it to a negative or fake amount, or take money out without checking the PIN, daily limit, or recording the transaction.



## Question 2: Inheritance

### Output
```text
=== Testing Vehicle Hierarchy (Distance: 20.0 km) ===
Reg: GR-1234-22 | Capacity: 15 | Type: Trotro | Route: Madina - Circle
Fare: GHS 15.00

Reg: GW-5678-23 | Capacity: 4 | Type: Taxi | AC: Yes
Fare: GHS 55.00

Reg: AS-9012-21 | Capacity: 45 | Type: IntercityBus | Company: STC
Fare: GHS 74.00

Reg: GT-3456-24 | Capacity: 35 | Type: IntercityBus | Company: VIP Jeoun | VIP | WiFi: Yes
Fare: GHS 119.00

Testing final method getRegistrationNumber(): GR-1234-22
```
### Answer
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle; overridden method is final
This happens because getRegistrationNumber() is declared final in Vehicle. Marking a method final prevents any subclass from changing its implementation, which guarantees that a vehicle's registration number behavior stays consistent and cannot be tampered with across the hierarchy.

## Question 3: Polymorphism

### Output
```text
=== Company Payroll ===
Ama Osei (EMP-001) - Full-Time Employee | Pay: GHS 4500.00
Kwame Mensah (EMP-002) - Full-Time Employee | Pay: GHS 6000.00
Kofi Boateng (EMP-003) - Part-Time Employee | Pay: GHS 2000.00
Esi Darko (EMP-004) - Contractor | Pay: GHS 3500.00

Total Payroll: GHS 16000.00
```
### Answer

#### Compile-Time Polymorphism 
- `FullTimeEmployee.java` the two overloaded constructors:
  - `public FullTimeEmployee(String name, String employeeId, double monthlySalary)`
  - `public FullTimeEmployee(String name, String employeeId, double monthlySalary, double bonus)`
- In `PayrollTest.java`, `new FullTimeEmployee("Ama Osei", "EMP-001", 4500.0)` calls the 3-argument constructor, while `new FullTimeEmployee("Kwame Mensah", "EMP-002", 5200.0, 800.0)` calls the 4-argument constructor. The compiler decides which one to use based on the number of arguments passed.

#### Run-Time Polymorphism 
  - The overridden `calculatePay()` and `getRole()` methods in `FullTimeEmployee.java`, `PartTimeEmployee.java`, and `Contractor.java`.
  - The loop inside `PayrollTest.calculateTotalPayroll(Employee[] staff)`, where `total += e.calculatePay();` is called on an `Employee` reference, and the loop inside `PayrollTest.main()`, where `System.out.println(e);` triggers `Employee.toString()`.
- Even though every element in `staff` is declared as type `Employee`, Java checks the actual object type at run time (`FullTimeEmployee`, `PartTimeEmployee`, or `Contractor`) and runs that class's own `calculatePay()` and `getRole()`.

#### Why Each Employee Prints the Right Role
`toString()` is only written once in `Employee.java`, and it calls `getRole()` and `calculatePay()`. Because of dynamic dispatch at run time, Java automatically calls the overridden `getRole()` and `calculatePay()` belonging to the actual subclass object, so each employee prints the right role and pay.

## Question 4: Abstraction

### Output
```text
=== Scheduling Notifications ===
Email to student@ug.edu.gh scheduled for 2026-12-28 08:00 AM
Push notification (Sakai Mobile) scheduled for 2026-12-28 08:00 AM

=== Sending Notifications ===
[EMAIL] To: student@ug.edu.gh | Subject: DCIT 201 Assignment 1
Body: Your submission has been received.
Scheduled for: 2026-12-28 08:00 AM

[SMS] To: 0241234567 | Reminder: Lecture starts at 8:00 AM.

[PUSH - Sakai Mobile] To: Michael | New announcement posted in DCIT 201.
Scheduled for: 2026-12-28 08:00 AM
```

### Answer
#### Instantiating `Notification` Directly
If you try to write `new Notification("user", "hello")`, Java refuses to compile the code and produces this compile error:
`error: Notification is abstract; cannot be instantiated`
Because `Notification` is an `abstract` class, it is an incomplete blueprint (its `send()` method has no body). You can only instantiate concrete subclasses like `EmailNotification`, `SmsNotification`, or `PushNotification` that implement `send()`.
### Why Notification is an Abstract Class and Schedulable is an Interface
Notification is an abstract class because all notifications share common state (recipient and message) and shared constructor/method logic (getRecipient(), getMessage(), getSummary()) (EmailNotification is a Notification).
Schedulable is an interface because scheduling is an optional capability ("can-do" relationship) that does not apply to every notification type. EmailNotification and PushNotification implement Schedulable, while SmsNotification does not.


### AI Tool Usage 
I used Gemini to help structure the assignment workflow, review formatting for README.md, debug compiler errors