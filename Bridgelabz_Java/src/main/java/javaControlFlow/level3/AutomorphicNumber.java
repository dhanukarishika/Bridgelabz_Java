/*
 * Q10. Check whether a number is automorphic
 * Practice the problem with a small runnable example.
 */
package javaControlFlow.level3;
public class AutomorphicNumber {
    // Compare the last digits of the square with the number.
    public static void main(String[] args) {
        int n = 76, divisor = 10, temp = n;
        while (temp >= 10) {
            divisor *= 10;
            temp /= 10;
        }
        System.out.println((n * n) % divisor == n);
    }
}
