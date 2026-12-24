# DCIT 201 Assignment 1 - Object-Oriented Programming Principles in Java

- **Full Name:** Jeroen Nii Atchere Cobblah
- **Student ID:** 22459513
- **Public Repository:** https://github.com/<your-username>/dcit201-assignment1-java-22459513

## How to Run Each Question

- **Q1 (Encapsulation):** `cd q1-encapsulation && javac *.java && java WalletTest`
- **Q2 (Inheritance):** `cd q2-inheritance && javac *.java && java VehicleTest`
- **Q3 (Polymorphism):** `cd q3-polymorphism && javac *.java && java PayrollTest`
- **Q4 (Abstraction):** `cd q4-abstraction && javac *.java && java NotificationTest`

## Program Outputs

### Question 1 (`WalletTest`)
Valid deposit: true
Invalid deposit (-50): false
Withdraw wrong PIN: false
Valid withdraw (500): true
Transfer 300 to wallet2: true
Withdraw > balance: false
Withdraw > daily limit: false
Change PIN (valid): true
Withdraw with new PIN (100): true
Invalid phone caught: Phone number must be 10 digits starting with 0.
Ama Mensah (024****567): GHS 5100.00
Kwame Boateng (020****543): GHS 300.00

### Question 2 (`VehicleTest`)
[UG-GEN-01] Balme Library (Operational)
[UG-CS-12] DCIT Lab 2 (Operational) - LabComputer (Core i7, 16GB RAM)
[UG-PJ-04] Lecture Hall B (Out of Service) - Projector (4200 lumens)

### Question 3 (`PayrollTest`)
[Email -> student@ug.edu.gh | Sakai Alert]: Assignment 1 deadline updated.
[SMS -> 0241234567]: Your MoMo transfer of GHS 300.00 succeeded.
[Generic -> Balme Desk]: Library closes at 10:00 PM.

### Question 4 (`NotificationTest`)
Payment 1 success: true
[MTN MoMo -> 0241234567] Paid GHS 350.00 | Remaining: GHS 650.00
Payment 2 success: true
[Card (*4821)] Charged GHS 1200.00 | Remaining limit: GHS 1300.00

## Question README Answers

### Question 1: Encapsulation
- Why there is no `setBalance()` and no `getPin()`:
No setBalance(): An arbitrary setter would let callers bypass deposit() and withdraw() checks—ignoring non-positive amounts, available balance, and dailyLimit / withdrawnToday tracking.
No getPin(): Exposing a getter would leak the secret credential to any caller in the program, defeating PIN verification; callers should only check validity indirectly (verifyPin inside the class) or rotate it via changePin(oldPin, newPin).
- What could go wrong if `balance` were `public`:
Arbitrary mutation & negative balances: Any class could set wallet.balance = -500.0 or wallet.balance = 999999.0 without triggering validation.

### Question 2: Inheritance
- Class hierarchy diagram:
CampusAsset
├── LabComputer
└── Projector
- Compiler error when overriding `getRegistrationNumber()` in `Taxi` and explanation:

### Question 3: Polymorphism
- Compile-time vs. run-time polymorphism:
- Why each employee prints the correct role from `Employee[]`:
- **Compile-time vs. runtime polymorphism:** Compile-time polymorphism binds calls statically during compilation (e.g., overloaded methods), whereas runtime polymorphism uses dynamic method dispatch so overridden instance methods execute based on the actual object in memory.
- **Role / behavior dispatch:** Even when referenced through a base type (such as `Employee` or `Notification`), Java invokes the concrete subclass's overridden method at runtime—printing each specific role or delivery format—as long as the method signature matches and is not `static`, `private`, or `final`.
- **Expected `NotificationTest` output:**
  ```text
  [Email -> student@ug.edu.gh | Sakai Alert]: Assignment 1 deadline updated.
  [SMS -> 0241234567]: Your MoMo transfer of GHS 300.00 succeeded.
  [Generic -> Balme Desk]: Library closes at 10:00 PM.

### Question 4: Abstraction
- Compiler error for `new Notification(...)` and explanation:
- Why `Notification` is an abstract class while `Schedulable` is an interface:


## AI Usage Disclosure
State whether you used any AI tool and how (for example, explaining concepts and compiler errors).
I used AI tools to help explain some errors and also help me push the assignment to github
