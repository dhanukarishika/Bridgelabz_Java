/*
 * Q6. Store and retrieve a typed value
 * Practice the problem with a small runnable example.
 */
package Generics;

public class GenericBox {
    // Demonstrate this operation using the relevant Java API.
    static class Box < T > {
        T value;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        Box < String > box = new Box <> ();
        box.value = "Java";
        System.out.println(box.value);
    }
}
