/*
 * Question: Implement deposits and withdrawals with balance validation.
 * Input: deposit 100, withdraw 40
 * Expected output: 60
 */
package TDD;

public class BankAccount {
    private int balance;

    // Return the current account balance.
    public int getBalance() {
        return balance;
    }

    // Add a positive amount to the balance.
    public void deposit(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }
        balance += amount;
    }

    // Withdraw money only when sufficient funds are available.
    public void withdraw(int amount) {
        if (amount <= 0 || amount > balance) {
            throw new IllegalArgumentException("Invalid withdrawal");
        }
        balance -= amount;
    }
}
