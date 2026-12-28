/*
 * Q7. Merge lists without duplicate values
 * Practice the problem with a small runnable example.
 */
package Collections.List;

public class MergeListsWithoutDuplicates {
    // Apply a list operation while preserving the required element order.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.List < Integer > first = java.util.Arrays.asList(1, 2, 3), second = java.util.Arrays.asList(3, 4, 5);
        java.util.List < Integer > merged = new java.util.ArrayList <> (new java.util.LinkedHashSet <> (first));
        for(int n : second) if(! merged.contains(n)) merged.add(n);
        System.out.println(merged);
    }
}
