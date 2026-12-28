/*
 * Q7. Display the number of days in a given month
 * Practice the problem with a small runnable example.
 */
package Strings.builtinfunctions;
public class MonthCalendar {
    // Read the length of the given month.
    public static void main(String[] args) {
        java.time.YearMonth month = java.time.YearMonth.of(2026, 2);
        System.out.println(month.lengthOfMonth());
    }
}
