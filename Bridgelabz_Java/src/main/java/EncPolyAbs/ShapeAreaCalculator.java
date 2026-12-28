/*
 * Q9. Calculate areas through abstract shapes
 * Practice the problem with a small runnable example.
 */
package EncPolyAbs;

public class ShapeAreaCalculator {
    // Demonstrate this operation using the relevant Java API.
    abstract static class Shape {
        abstract double area();
    }
    static class Circle extends Shape {
        double radius;
        Circle(double r) {
            radius = r;
        }
        double area() {
            return Math.PI * radius * radius;
        }
    }
    static class Square extends Shape {
        double side;
        Square(double s) {
            side = s;
        }
        double area() {
            return side * side;
        }
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        for(Shape shape : new Shape[] {
            new Circle(2), new Square(3)
        }) System.out.println(shape.area());
    }
}
