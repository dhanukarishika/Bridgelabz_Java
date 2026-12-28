/*
 * Q8. Model deposits as an object method
 * Practice the problem with a small runnable example.
 */
package ObjectOrientedFundamental.level1;

public class BankDeposit {
    // Store related data in an object and operate on it through methods.
    private double balance;
    BankDeposit(double initial) {
        balance = initial;
    }
    void deposit(double amount) {
        if(amount <= 0) throw new IllegalArgumentException();
        balance += amount;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        BankDeposit bank = new BankDeposit(100);
        bank.deposit(50);
        System.out.println(bank.balance);
    }
}
