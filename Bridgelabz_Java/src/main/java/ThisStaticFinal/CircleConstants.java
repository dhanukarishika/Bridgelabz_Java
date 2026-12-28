/*
 * Q9. Use final constant PI for circle area
 * Practice the problem with a small runnable example.
 */
package ThisStaticFinal;

public class CircleConstants {
    // Demonstrate this operation using the relevant Java API.
    static final double PI = Math.PI;
    double radius;
    CircleConstants(double r) {
        radius = r;
    }
    double area() {
        return PI * radius * radius;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(new CircleConstants(3).area());
    }
}
