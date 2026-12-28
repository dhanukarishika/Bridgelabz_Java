/*
 * Q10. Convert Celsius to Fahrenheit
 * Implement Celsius conversion and executable checks for boundary cases.
 */
package TDD;

public class TemperatureConverter {
    // Apply the Celsius-to-Fahrenheit conversion formula.
    public static double toFahrenheit(double celsius) {
        if(! Double.isFinite(celsius)) {
            throw new IllegalArgumentException("Temperature must be finite");
        }
        return celsius * 9.0 / 5.0 + 32.0;
    }
    // Verify freezing, boiling, and invalid input cases.
    public static void runChecks() {
        if(toFahrenheit(0) != 32 || toFahrenheit(100) != 212) {
            throw new AssertionError("Temperature conversion checks failed");
        }
        try {
            toFahrenheit(Double.NaN);
            throw new AssertionError("NaN should be rejected");
        } catch(IllegalArgumentException expected) {
            // Expected validation failure.
        }
    }
    public static void main(String[] args) {
        runChecks();
        System.out.println("Temperature conversion checks passed");
    }
}
