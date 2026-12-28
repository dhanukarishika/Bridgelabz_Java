/*
 * Q6. Find first non-repeating character with a map
 * Practice the problem with a small runnable example.
 */
package HashMaps;

public class FirstNonRepeatingCharacter {
    // Use map keys to locate, group, or count values efficiently.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        String s = "swiss";
        java.util.Map < Character, Integer > counts = new java.util.LinkedHashMap <> ();
        for(char c : s.toCharArray()) counts.merge(c, 1, Integer:: sum);
        counts.forEach((c, n) -> {
            if(n == 1) System.out.println(c);
        });
    }
}
