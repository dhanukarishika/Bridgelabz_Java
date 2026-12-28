/*
 * Q9. Sort numbers in ascending and descending order
 * Practice the problem with a small runnable example.
 */
package Collections.List;

public class SortList {
    // Apply a list operation while preserving the required element order.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.List < Integer > nums = new java.util.ArrayList <> (java.util.Arrays.asList(8, 2, 5));
        java.util.Collections.sort(nums);
        System.out.println("Ascending: " + nums);
        nums.sort(java.util.Collections.reverseOrder());
        System.out.println("Descending: " + nums);
    }
}
