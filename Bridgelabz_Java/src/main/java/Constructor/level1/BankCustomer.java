/*
 * Q9. Use overloaded constructors for a bank customer
 * Practice the problem with a small runnable example.
 */
package Constructor.level1;

public class BankCustomer {
    // Initialize object state through constructors and show the result.
    String name;
    int id;
    BankCustomer(String name) {
        this(name, 0);
    }
    BankCustomer(String name, int id) {
        this.name = name;
        this.id = id;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(new BankCustomer("Riya", 17).name);
    }
}
