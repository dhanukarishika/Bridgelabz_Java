/*
 * Q5. Initialize a cart with defensive copying
 * Practice the problem with a small runnable example.
 */
package Constructor.level2;

public class ShoppingCart {
    // Initialize object state through constructors and show the result.
    java.util.List < String > items;
    ShoppingCart(java.util.List < String > items) {
        this.items = new java.util.ArrayList <> (items);
    }
    java.util.List < String > getItems() {
        return new java.util.ArrayList <> (items);
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        ShoppingCart cart = new ShoppingCart(java.util.Arrays.asList("Book", "Pen"));
        System.out.println(cart.getItems());
    }
}
