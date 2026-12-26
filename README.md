# DCIT 201 Assignment 1: Object-Oriented Programming in Java

**Name:** Umar Mohammed Amin  
**Student ID:** 22445895  
**Public repository:** `https://github.com/aristocratguy/dcit201-assignment1-java-22445895`

## Running the questions

Use JDK 16 or later because Q3 and Q4 use pattern matching with `instanceof`. Open a terminal in the relevant question folder and run its commands:

| Question | Commands |
| --- | --- |
| Q1 | `javac *.java` then `java WalletTest` |
| Q2 | `javac *.java` then `java VehicleTest` |
| Q3 | `javac *.java` then `java PayrollTest` |
| Q4 | `javac *.java` then `java NotificationTest` |

Each question compiles and runs on its own. No package statements are used.

## Q1: Encapsulation

### Why there is no `setBalance()` or `getPin()`

There is no `setBalance()` because callers could set any value, including a negative balance or a value that skips the wallet's transaction rules. Deposits, withdrawals and transfers must go through methods that validate the operation. There is no `getPin()` because returning the PIN would expose a secret that outside code does not need. If `balance` were public, any code could change it directly, bypassing the PIN, balance and daily withdrawal limit checks.

### Output

```text
Valid deposit: true
Invalid deposit: false
Withdrawal with wrong PIN: false
Successful withdrawal: true
Transfer to Kojo: true
Withdrawal larger than balance: false
Withdrawal over daily limit: false
PIN change: true
Invalid phone number caught: Phone number must be 10 digits and start with 0.

Wallets at the end:
Ama Mensah (024****567): GHS 4500.00
Kojo Asare (020****543): GHS 500.00
Ama transaction count: 3
Kojo transaction count: 1
```

## Q2: Inheritance

### Class hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Attempt to override `getRegistrationNumber()` in `Taxi`

The compiler reports:

```text
Taxi.java:4: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "GR-9999-99"; }
                  ^
  overridden method is final
1 error
```

`Vehicle.getRegistrationNumber()` is declared `final`, so Java does not allow a subclass to replace its implementation. The registration number remains available through the inherited method.

### Output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Legon to Madina
Fare for 20 km: GHS 18.00

Reg: GR-5678-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00

Reg: AS-2468-25 | Capacity: 45 | Company: Coastal Express
Fare for 20 km: GHS 50.00

Reg: BA-1357-25 | Capacity: 30 | Company: Comfort Line | Wi-Fi: Yes
Fare for 20 km: GHS 90.00
```

## Q3: Polymorphism

Overloading `calculateBonus(Employee)` and `calculateBonus(Employee, double)` is compile-time polymorphism: the compiler selects a method by its argument list. Run-time polymorphism appears when `calculatePay()` and `getRole()` are called on an `Employee` reference. Java uses the actual object's overridden method, so the hourly worker, commission employee and intern report their own pay and role even though the array type is `Employee[]`.

### Output

```text
S001 | Esi Boateng | Salaried | Pay: GHS 5000.00
H002 | Kofi Mensah | Hourly | Pay: GHS 4375.00
C003 | Akua Owusu | Commission | Pay: GHS 4000.00
I004 | Yaw Addo | Intern | Pay: GHS 1200.00
Total payroll: GHS 14575.00
10% bonus for Esi Boateng: GHS 500.00
15% bonus for Esi Boateng: GHS 750.00
Esi Boateng is on a fixed amount.
Kofi Mensah worked 170.0 hours.
Akua Owusu sold GHS 20000.00.
Yaw Addo is on a fixed amount.
```

## Q4: Abstraction

`Notification` is an abstract class because all notification channels share stored state (recipient and message) and a common `send()` implementation, while each channel supplies its own channel name, recipient validation and cost. `Schedulable` is an interface because scheduling is a capability that only some notification types have. SMS and email implement it; push notifications do not.

`new Notification(...)` does not compile because `Notification` is abstract. An abstract class can declare methods without implementations, so Java requires a concrete subclass to provide the missing channel-specific behavior before it can be instantiated.

### Output

```text
SMS to 0241234567: This is a longer SMS message u... (GHS 0.10)
Email to student@example.com: Your assignment is due soon. (GHS 0.00)
Push notification to tok_12345678: A new notice is available. (GHS 0.00)
Failed to send SMS: invalid recipient.
Total cost: GHS 0.10
SMS scheduled for 2026-11-20 09:00 to 0241234567
Email scheduled for 2026-11-20 09:00 to student@example.com
```

## AI Tool Use

ChatGPT was used to interpret the assignment, draft code, explain Java concepts, and understand compiler output.
