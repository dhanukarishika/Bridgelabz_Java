/*
 * Q8. Initialize laptop specifications with a constructor
 * Practice the problem with a small runnable example.
 */
package Constructor.level1;

public class Laptop {
    // Initialize object state through constructors and show the result.
    String brand;
    int ramGB;
    Laptop(String brand, int ramGB) {
        this.brand = brand;
        this.ramGB = ramGB;
    }
    String describe() {
        return brand + " " + ramGB + "GB";
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(new Laptop("Dell", 16).describe());
    }
}
