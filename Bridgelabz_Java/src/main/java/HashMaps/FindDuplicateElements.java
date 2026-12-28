/*
 * Q8. Identify duplicates using a HashMap
 * Practice the problem with a small runnable example.
 */
package HashMaps;

public class FindDuplicateElements {
    // Use map keys to locate, group, or count values efficiently.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        int[] nums = {
            2, 3, 2, 4, 3
        };
        java.util.Map < Integer, Integer > counts = new java.util.HashMap <> ();
        for(int n : nums) counts.merge(n, 1, Integer:: sum);
        counts.forEach((n, count) -> {
            if(count > 1) System.out.println(n);
        });
    }
}
