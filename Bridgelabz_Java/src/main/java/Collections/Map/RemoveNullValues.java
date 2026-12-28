/*
 * Q9. Remove null values from a map
 * Practice the problem with a small runnable example.
 */
package Collections.Map;

public class RemoveNullValues {
    // Use map keys to locate, group, or count values efficiently.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.Map < String, String > values = new java.util.HashMap <> ();
        values.put("first", "yes");
        values.put("second", null);
        values.values().removeIf(java.util.Objects:: isNull);
        System.out.println(values);
    }
}
