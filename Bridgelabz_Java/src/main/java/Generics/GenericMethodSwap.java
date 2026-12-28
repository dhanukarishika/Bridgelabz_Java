/*
 * Q9. Swap two generic array elements
 * Use a type-safe generic method to exchange elements by index.
 */
package Generics;

public class GenericMethodSwap {
    // Validate both indices before changing the original array.
    public static <T> void swap(T[] array, int first, int second) {
        if (array == null || first < 0 || second < 0
                || first >= array.length || second >= array.length) {
            throw new IllegalArgumentException("Invalid array or index");
        }

        T temporary = array[first];
        array[first] = array[second];
        array[second] = temporary;
    }

    public static void main(String[] args) {
        String[] words = {"one", "two", "three"};
        swap(words, 0, 2);
        System.out.println(java.util.Arrays.toString(words));
    }
}
