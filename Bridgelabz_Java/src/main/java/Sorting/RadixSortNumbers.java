/*
 * Q9. Sort non-negative numbers using radix sort
 * Practice the problem with a small runnable example.
 */
package Sorting;

public class RadixSortNumbers {
    // Compare and rearrange the numbers using the requested sorting algorithm.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        int[] a = {
            170, 45, 75, 90, 802, 24
        };
        int max = java.util.Arrays.stream(a).max().orElse(0);
        for(long exp = 1; max / exp > 0; exp *= 10) {
            int[] output = new int[a.length], count = new int[10];
            for(int n : a) count[(int)(n / exp % 10)]++;
            for(int i = 1; i < 10; i++) count[i] += count[i - 1];
            for(int i = a.length - 1; i >= 0; i--) output[-- count[(int)(a[i] / exp % 10)]] = a[i];
            a = output;
        }
        System.out.println(java.util.Arrays.toString(a));
    }
}
