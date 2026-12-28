/*
 * Q8. Sort integers using Shell sort
 * Practice the problem with a small runnable example.
 */
package Sorting;

public class ShellSortIntegers {
    // Compare and rearrange the numbers using the requested sorting algorithm.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        int[] a = {
            9, 4, 7, 2, 1
        };
        for(int gap = a.length / 2; gap > 0; gap /= 2) for(int i = gap; i < a.length; i++) {
            int value = a[i], j = i;
            while(j >= gap && a[j - gap] > value) {
                a[j] = a[j - gap];
                j -= gap;
            }
            a[j] = value;
        }
        System.out.println(java.util.Arrays.toString(a));
    }
}
