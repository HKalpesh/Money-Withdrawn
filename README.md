# Multithreaded Money Withdrawal System

## About the Project

The Multithreaded Money Withdrawal System is a simple Java application I developed from scratch to understand multithreading and synchronization in Java.

The application simulates a situation where multiple members try to withdraw money from the same bank account at the same time.

Each member's withdrawal request is handled by a separate thread. Since all threads share the same account balance, synchronization is used to prevent multiple threads from modifying the balance simultaneously.

The system checks the requested withdrawal amount and available balance before processing each transaction.

## Features

- Multiple withdrawal requests using separate threads.
- Shared bank balance accessed by multiple threads.
- Validation of withdrawal amounts.
- Check available balance before processing a withdrawal.
- Successful withdrawal when sufficient balance is available.
- Reject withdrawal requests when the balance is insufficient.
- Synchronized withdrawal method to prevent concurrent balance modifications.
- Display transaction status and remaining balance in the console.

## Technology Used

- **Language:** Java
- **Concepts:** Multithreading, Synchronization, Runnable Interface, OOP
- **IDE:** IntelliJ IDEA

## Project Structure

```text
MoneyWithdrawn/
│
├── Main.java
├── Member.java
└── Withdraw.java
```

### File Description

**1. Main.java**
- Creates a shared withdrawal object with an initial balance of 10,000.
- Creates multiple members with different withdrawal requests.
- Creates and starts separate threads for each member.

**2. Member.java**
- Implements the `Runnable` interface.
- Stores the member's name, withdrawal amount, and shared withdrawal object.
- Calls the withdrawal method when its thread executes.

**3. Withdraw.java**
- Maintains the shared account balance.
- Validates whether the requested withdrawal amount is greater than zero.
- Checks whether sufficient balance is available.
- Deducts the amount after a successful withdrawal.
- Uses the `synchronized` keyword to ensure that only one thread at a time can execute the withdrawal method on the shared object.

## How It Works

1. The application creates a shared account balance of 10,000.
2. Four members are created with different withdrawal requests.
3. Each member is assigned a separate thread.
4. All four threads are started.
5. Each thread calls the `withDrawMoney()` method.
6. The method first checks whether the requested amount is valid.
7. It then checks whether sufficient balance is available.
8. If the balance is sufficient, the requested amount is deducted.
9. Otherwise, the withdrawal is rejected.
10. The remaining balance is displayed after each valid withdrawal attempt.

Since the withdrawal method is synchronized, multiple threads cannot update the shared balance at the same time.

## Example Scenario

The application starts with a balance of 10,000.

| Member | Requested Amount |
|---|---:|
| Kalpesh | 3,000 |
| Adi | 0 |
| Pranav | 5,000 |
| Soham | 3,000 |

The application processes these requests using separate threads.

Depending on the order in which the threads acquire the lock, the withdrawal results may differ. However, the shared balance will not become negative through these withdrawal operations.

## How to Run

1. Clone the repository:

```bash
git clone https://github.com/HKalpesh/Money-Withdrawn.git
```

2. Open the project in IntelliJ IDEA or another Java IDE.

3. Make sure Java is installed and configured.

4. Compile the Java files:

```bash
javac Main.java Member.java Withdraw.java
```

5. Run the application:

```bash
java Main
```

## Java Concepts Practiced

While developing this project independently, I gained practical experience with:

- Creating and managing multiple threads.
- Implementing the `Runnable` interface.
- Using the `Thread` class.
- Understanding concurrent execution.
- Working with shared resources.
- Understanding race conditions.
- Using the `synchronized` keyword.
- Protecting shared data from concurrent modifications.
- Applying object-oriented programming concepts.

## Future Improvements

- Allow users to enter withdrawal amounts dynamically.
- Add deposit functionality.
- Introduce account numbers and multiple bank accounts.
- Maintain transaction history.
- Add a menu-driven interface.
- Display a final account statement after all threads complete.

---

**Project Status:** Basic implementation completed.

**Developed independently as a hands-on project to strengthen my understanding of Java multithreading, synchronization, and concurrent programming.**
