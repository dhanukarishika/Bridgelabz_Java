/*
 * Q8. Validate an order at construction time
 * Practice the problem with a small runnable example.
 */
package Constructor.level3;

public class ValidatedOrder {
    // Initialize object state through constructors and show the result.
    int quantity;
    double price;
    ValidatedOrder(int quantity, double price) {
        if(quantity < 1 || price < 0) throw new IllegalArgumentException();
        this.quantity = quantity;
        this.price = price;
    }
    double total() {
        return quantity * price;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(new ValidatedOrder(3, 49.5).total());
    }
}
