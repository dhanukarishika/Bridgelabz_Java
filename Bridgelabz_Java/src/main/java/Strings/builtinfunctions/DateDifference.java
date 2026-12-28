/*
 * Q5. Find days between two dates
 * Practice the problem with a small runnable example.
 */
package Strings.builtinfunctions;
public class DateDifference {
    // Calculate the days between dates.
    public static void main(String[] args) {
        java.time.LocalDate a = java.time.LocalDate.of(2026, 1, 1);
        java.time.LocalDate b = java.time.LocalDate.of(2026, 1, 31);
        System.out.println(java.time.temporal.ChronoUnit.DAYS.between(a, b));
    }
}
