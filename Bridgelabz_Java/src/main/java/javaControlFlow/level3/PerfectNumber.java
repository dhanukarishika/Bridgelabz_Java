/*
 * Q7. Check whether a number is perfect
 * Practice the problem with a small runnable example.
 */
package javaControlFlow.level3;
public class PerfectNumber {
    // Sum all proper divisors.
    public static void main(String[] args) {
        int n = 28, sum = 0;
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) sum += i;
        }
        System.out.println(sum == n && n > 1);
    }
}
