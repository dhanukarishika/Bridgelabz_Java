/*
 * Q9. Calculate a discount using a product object
 * Practice the problem with a small runnable example.
 */
package ObjectOrientedFundamental.level1;

public class ProductDiscount {
    // Store related data in an object and operate on it through methods.
    double price, discount;
    ProductDiscount(double price, double discount) {
        this.price = price;
        this.discount = discount;
    }
    double finalPrice() {
        return price * (1 - discount / 100);
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(new ProductDiscount(1000, 10).finalPrice());
    }
}
