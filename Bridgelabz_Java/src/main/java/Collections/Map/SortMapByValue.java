/*
 * Q6. Sort map entries by numeric values
 * Practice the problem with a small runnable example.
 */
package Collections.Map;

public class SortMapByValue {
    // Use map keys to locate, group, or count values efficiently.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.Map < String, Integer > marks = new java.util.HashMap <> ();
        marks.put("Ana", 85);
        marks.put("Ben", 95);
        marks.put("Cara", 90);
        marks.entrySet().stream().sorted(java.util.Map.Entry.comparingByValue()).forEach(System.out:: println);
    }
}
