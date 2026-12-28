/*
 * Q9. Track and update product inventory
 * Practice the problem with a small runnable example.
 */
package ObjectOrientedFundamental.level2;

public class InventoryItem {
    // Store related data in an object and operate on it through methods.
    int stock;
    InventoryItem(int stock) {
        this.stock = stock;
    }
    void sell(int n) {
        if(n < 0 || n > stock) throw new IllegalArgumentException();
        stock -= n;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        InventoryItem item = new InventoryItem(10);
        item.sell(3);
        System.out.println(item.stock);
    }
}
