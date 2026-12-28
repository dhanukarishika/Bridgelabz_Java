/*
 * Q9. Group anagrams using a map
 * Practice the problem with a small runnable example.
 */
package HashMaps;

public class AnagramGrouping {
    // Use map keys to locate, group, or count values efficiently.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        String[] words = {
            "eat", "tea", "tan", "ate"
        };
        java.util.Map < String, java.util.List < String >> groups = new java.util.HashMap <> ();
        for(String word : words) {
            char[] chars = word.toCharArray();
            java.util.Arrays.sort(chars);
            groups.computeIfAbsent(new String(chars), k -> new java.util.ArrayList <> ()).add(word);
        }
        System.out.println(groups.values());
    }
}
