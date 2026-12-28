/*
 * Q10. Find most frequent words using a map
 * Practice the problem with a small runnable example.
 */
package Collections.Map;

public class TopFrequentWords {
    // Use map keys to locate, group, or count values efficiently.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        String[] words = {
            "java", "map", "java", "list", "map", "java"
        };
        java.util.Map < String, Integer > freq = new java.util.HashMap <> ();
        for(String word : words) freq.merge(word, 1, Integer:: sum);
        freq.entrySet().stream().sorted((a, b) -> Integer.compare(b.getValue(), a.getValue())).limit(2).forEach(System.out:: println);
    }
}
