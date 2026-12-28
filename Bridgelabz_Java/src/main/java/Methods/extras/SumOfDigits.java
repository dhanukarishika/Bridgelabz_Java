/*
 * Q10. Sum the digits of an integer
 * Practice the problem with a small runnable example.
 */
package Methods.extras;
public class SumOfDigits {
    // Add each digit to the total.
    public static void main(String[] args) {
        int number = 4729, sum = 0;
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        System.out.println(sum);
    }
}
