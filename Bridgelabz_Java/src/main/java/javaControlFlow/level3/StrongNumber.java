/*
 * Q8. Check whether a number is a strong number
 * Practice the problem with a small runnable example.
 */
package javaControlFlow.level3;
public class StrongNumber {
    // Sum the factorial of every digit.
    public static void main(String[] args) {
        int n = 145, rest = n, sum = 0;
        while (rest > 0) {
            int d = rest % 10, factorial = 1;
            for (int i = 2; i <= d; i++) factorial *= i;
            sum += factorial;
            rest /= 10;
        }
        System.out.println(sum == n);
    }
}
