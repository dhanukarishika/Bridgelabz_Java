/*
 * Q7. Find first unique word with insertion order
 * Practice the problem with a small runnable example.
 */
package Collections.Map;

public class FirstNonRepeatingWord {
    // Use map keys to locate, group, or count values efficiently.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        String[] words = {
            "one", "two", "one", "three"
        };
        java.util.Map < String, Integer > freq = new java.util.LinkedHashMap <> ();
        for(String word : words) freq.merge(word, 1, Integer:: sum);
        for(java.util.Map.Entry < String, Integer > entry : freq.entrySet()) if(entry.getValue() == 1) {
            System.out.println(entry.getKey());
            break;
        }
    }
}
