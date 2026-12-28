/*
 * Q6. Check whether a date falls in a leap year
 * Practice the problem with a small runnable example.
 */
package Strings.builtinfunctions;
public class LeapYearCheck {
    // Check the leap-year flag on a date.
    public static void main(String[] args) {
        java.time.LocalDate date = java.time.LocalDate.of(2028, 2, 1);
        System.out.println(date.isLeapYear());
    }
}
