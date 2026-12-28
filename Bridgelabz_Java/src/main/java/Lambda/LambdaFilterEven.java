/*
 * Q5. Filter even integers using Predicate
 * Practice the problem with a small runnable example.
 */
package Lambda;

public class LambdaFilterEven {
    // Express a single operation using a functional interface and lambda.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.function.Predicate < Integer > even = n -> n % 2 == 0;
        for(int n : new int[] {
            1, 2, 3, 4
        }) if(even.test(n)) System.out.println(n);
    }
}
