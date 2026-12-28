/*
 * Q10. Calculate a ticket fare from trip details
 * Practice the problem with a small runnable example.
 */
package ObjectOrientedFundamental.level2;

public class BusTicket {
    // Store related data in an object and operate on it through methods.
    int distance;
    BusTicket(int distance) {
        this.distance = distance;
    }
    double fare() {
        return 10 + 2.5 * distance;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(new BusTicket(15).fare());
    }
}
