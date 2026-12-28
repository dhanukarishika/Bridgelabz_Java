/*
 * Q7. Encapsulate a temperature reading
 * Practice the problem with a small runnable example.
 */
package ObjectOrientedFundamental.level1;

public class TemperatureReading {
    // Store related data in an object and operate on it through methods.
    private double celsius;
    TemperatureReading(double celsius) {
        this.celsius = celsius;
    }
    double fahrenheit() {
        return celsius * 9 / 5 + 32;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(new TemperatureReading(25).fahrenheit());
    }
}
