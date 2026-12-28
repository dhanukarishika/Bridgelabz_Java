/*
 * Q10. Find the most frequent integer
 * Practice the problem with a small runnable example.
 */
package HashMaps;

public class MostFrequentElement {
    // Use map keys to locate, group, or count values efficiently.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        int[] nums = {
            2, 2, 3, 3, 3, 4
        };
        java.util.Map < Integer, Integer > counts = new java.util.HashMap <> ();
        for(int n : nums) counts.merge(n, 1, Integer:: sum);
        System.out.println(java.util.Collections.max(counts.entrySet(), java.util.Map.Entry.comparingByValue()).getKey());
    }
}
