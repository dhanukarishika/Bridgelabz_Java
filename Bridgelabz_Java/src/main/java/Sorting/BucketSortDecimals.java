/*
 * Q10. Sort decimal numbers with bucket sort
 * Practice the problem with a small runnable example.
 */
package Sorting;

public class BucketSortDecimals {
    // Compare and rearrange the numbers using the requested sorting algorithm.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        double[] a = {
            0.42, 0.12, 0.89, 0.31
        };
        java.util.List < java.util.List < Double >> buckets = new java.util.ArrayList <> ();
        for(int i = 0; i < a.length; i++) buckets.add(new java.util.ArrayList <> ());
        for(double n : a) buckets.get(Math.min(a.length - 1, (int)(n * a.length))).add(n);
        int index = 0;
        for(java.util.List < Double > bucket : buckets) {
            java.util.Collections.sort(bucket);
            for(double n : bucket) a[index++] = n;
        }
        System.out.println(java.util.Arrays.toString(a));
    }
}
