/*
 * Q8. Use SuppressWarnings for a legacy API
 * Practice the problem with a small runnable example.
 */
package Annotation;

public class SuppressWarningsDemo {
    // Demonstrate how Java annotation metadata is declared or inspected.
    @SuppressWarnings({
        "rawtypes", "unchecked"
    }) static java.util.List < String > legacy() {
        java.util.List raw = new java.util.ArrayList();
        raw.add("Java");
        return raw;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(legacy());
    }
}
