/*
 * Q10. Model composition between orders and line items
 * Practice the problem with a small runnable example.
 */
package ObjectModeling;

public class OrderItemComposition {
    // Demonstrate this operation using the relevant Java API.
    static class Item {
        String name;
        int quantity;
        Item(String n, int q) {
            name = n;
            quantity = q;
        }
    }
    private final java.util.List < Item > items = new java.util.ArrayList <> ();
    void addItem(String name, int quantity) {
        items.add(new Item(name, quantity));
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        OrderItemComposition order = new OrderItemComposition();
        order.addItem("Pen", 2);
        System.out.println(order.items.get(0).name);
    }
}
