/*
 * Q7. Count character frequency using a HashMap
 * Practice the problem with a small runnable example.
 */
package HashMaps;

public class CharacterFrequency {
    // Use map keys to locate, group, or count values efficiently.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.Map < Character, Integer > frequency = new java.util.HashMap <> ();
        for(char c : "banana".toCharArray()) frequency.merge(c, 1, Integer:: sum);
        System.out.println(frequency);
    }
}
