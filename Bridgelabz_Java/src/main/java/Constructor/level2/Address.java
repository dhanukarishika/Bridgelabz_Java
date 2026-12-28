/*
 * Q7. Create an immutable address object
 * Practice the problem with a small runnable example.
 */
package Constructor.level2;

public class Address {
    // Initialize object state through constructors and show the result.
    private final String city;
    Address(String city) {
        this.city = java.util.Objects.requireNonNull(city);
    }
    public String getCity() {
        return city;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(new Address("Chennai").getCity());
    }
}
