# DCIT 201 Assignment 1: Java OOP

**Name:** Appiagyei David
**ID:** 22443142

## How to run
Run each question from inside its own folder.

| Folder | Commands |
|---|---|
| q1-encapsulation | `javac *.java` then `java WalletTest` |
| q2-Encapsulation | `javac *.java` then `java VehicleTest` |
| q3-Polymorphism | `javac *.java` then `java PayrollTest` |
| q4-Abstraction | `javac *.java` then `java NotificationTest` |

## Question 1: Encapsulation
`MomoWallet` has no `setBalance()` because the balance should only change through deposits, withdrawals and transfers, which apply the rules. It has no `getPin()` because outside code never needs to read the PIN; the wallet checks it itself.

If `balance` were public, any class could set it to a negative or made-up value, skipping the PIN, funds and daily limit checks.

## Question 2: Inheritance
```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Expected error when overriding `getRegistrationNumber()` in `Taxi`:
```
error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final
```
The method is `final` in `Vehicle`, so subclasses inherit it but cannot replace it.

## Question 3: Polymorphism
**Compile-time:** the two `Payroll.calculateBonus` methods are overloaded. The compiler picks one from the arguments.

**Run-time:** subclasses override `calculatePay()` and `getRole()`. Java picks the version from the actual object.

Each employee prints the correct role although the array is `Employee[]` because each element still refers to its own subclass object. `toString()` calls `getRole()`, which is resolved at run time.

## Question 4: Abstraction
Expected error for `new Notification("a", "b")` in `main`:
```
error: Notification is abstract; cannot be instantiated
```
A plain `Notification` is incomplete: `getChannel()`, `isValidRecipient()` and `getCost()` have no bodies.

`Notification` is an abstract class because all notifications share fields and the `send()` method. `Schedulable` is an interface because it is an optional ability: SMS and email can be scheduled, but push cannot.

## AI Usage
Claude identified errors,and helped in the README explanations
