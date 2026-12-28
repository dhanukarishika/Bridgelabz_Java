/*
 * Q10. Sum a list of Number values
 * Practice the problem with a small runnable example.
 */
package Generics;

public class BoundedNumberCalculator {
    // Demonstrate this operation using the relevant Java API.
    static double sum(java.util.List < ? extends Number > values) {
        double sum = 0;
        for(Number value : values) sum += value.doubleValue();
        return sum;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(sum(java.util.Arrays.asList(5, 10, 2.5)));
    }
}
