/*
 * Q4. Sort strings using a lambda comparator
 * Practice the problem with a small runnable example.
 */
package Lambda;

public class LambdaComparator {
    // Express a single operation using a functional interface and lambda.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.List < String > names = new java.util.ArrayList <> (java.util.Arrays.asList("Charlie", "Al", "Bea"));
        names.sort((a, b) -> Integer.compare(a.length(), b.length()));
        System.out.println(names);
    }
}
