/*
 * Q7. Print messages using Consumer
 * Practice the problem with a small runnable example.
 */
package Lambda;

public class LambdaGreeting {
    // Express a single operation using a functional interface and lambda.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.function.Consumer < String > greet = name -> System.out.println("Hello " + name);
        greet.accept("Riya");
    }
}
