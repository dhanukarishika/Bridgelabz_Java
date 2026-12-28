/*
 * Q9. Check whether a number is neon
 * Practice the problem with a small runnable example.
 */
package javaControlFlow.level3;
public class NeonNumber {
    // Add the digits of the square and compare them with the number.
    public static void main(String[] args) {
        int n = 9, square = n * n, sum = 0;
        while (square > 0) {
            sum += square % 10;
            square /= 10;
        }
        System.out.println(sum == n);
    }
}
