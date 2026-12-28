/*
 * Q10. Find missing integers in a range
 * Practice the problem with a small runnable example.
 */
package Collections.List;

public class MissingNumbers {
    // Apply a list operation while preserving the required element order.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.List < Integer > nums = java.util.Arrays.asList(1, 3, 5, 6);
        for(int i = 1; i <= 6; i++) if(! nums.contains(i)) System.out.println(i);
    }
}
