/*
 * Q7. Initialize rectangle dimensions using a constructor
 * Practice the problem with a small runnable example.
 */
package Constructor.level1;

public class Rectangle {
    // Initialize object state through constructors and show the result.
    double width, height;
    Rectangle(double w, double h) {
        if(w <= 0 || h <= 0) throw new IllegalArgumentException("positive dimensions required");
        width = w;
        height = h;
    }
    double area() {
        return width * height;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        Rectangle x = new Rectangle(5, 4);
        System.out.println(x.area());
    }
}
