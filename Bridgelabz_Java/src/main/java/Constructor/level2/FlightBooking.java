/*
 * Q8. Demonstrate overloaded constructors for bookings
 * Practice the problem with a small runnable example.
 */
package Constructor.level2;

public class FlightBooking {
    // Initialize object state through constructors and show the result.
    String destination;
    int seats;
    FlightBooking(String destination) {
        this(destination, 1);
    }
    FlightBooking(String destination, int seats) {
        if(seats < 1) throw new IllegalArgumentException();
        this.destination = destination;
        this.seats = seats;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(new FlightBooking("Delhi", 2).seats);
    }
}
