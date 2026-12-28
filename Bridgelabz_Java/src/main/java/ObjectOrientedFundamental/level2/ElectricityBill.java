/*
 * Q7. Calculate an electricity bill with an object
 * Practice the problem with a small runnable example.
 */
package ObjectOrientedFundamental.level2;

public class ElectricityBill {
    // Store related data in an object and operate on it through methods.
    int units;
    ElectricityBill(int units) {
        this.units = units;
    }
    double bill() {
        return Math.min(units, 100) * 2.0 + Math.max(0, units - 100) * 3.5;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(new ElectricityBill(140).bill());
    }
}
