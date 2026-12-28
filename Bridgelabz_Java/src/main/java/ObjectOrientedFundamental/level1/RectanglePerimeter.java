/*
 * Q10. Calculate perimeter with object fields
 * Practice the problem with a small runnable example.
 */
package ObjectOrientedFundamental.level1;

public class RectanglePerimeter {
    // Store related data in an object and operate on it through methods.
    double width, height;
    RectanglePerimeter(double width, double height) {
        this.width = width;
        this.height = height;
    }
    double perimeter() {
        return 2 * (width + height);
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(new RectanglePerimeter(5, 8).perimeter());
    }
}
