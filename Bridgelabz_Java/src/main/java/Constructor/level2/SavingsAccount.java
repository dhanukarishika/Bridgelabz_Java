/*
 * Q9. Initialize an account with validated balance
 * Practice the problem with a small runnable example.
 */
package Constructor.level2;

public class SavingsAccount {
    // Initialize object state through constructors and show the result.
    double balance;
    SavingsAccount(double balance) {
        if(balance < 0) throw new IllegalArgumentException();
        this.balance = balance;
    }
    void deposit(double amount) {
        if(amount <= 0) throw new IllegalArgumentException();
        balance += amount;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        SavingsAccount account = new SavingsAccount(1000);
        account.deposit(500);
        System.out.println(account.balance);
    }
}
