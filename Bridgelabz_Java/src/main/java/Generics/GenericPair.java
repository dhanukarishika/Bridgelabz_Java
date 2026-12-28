/*
 * Q7. Model a pair with two type parameters
 * Practice the problem with a small runnable example.
 */
package Generics;

public class GenericPair {
    // Demonstrate this operation using the relevant Java API.
    static class Pair < A, B > {
        final A first;
        final B second;
        Pair(A a, B b) {
            first = a;
            second = b;
        }
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        Pair < String, Integer > pair = new Pair <> ("Age", 21);
        System.out.println(pair.first + ": " + pair.second);
    }
}
