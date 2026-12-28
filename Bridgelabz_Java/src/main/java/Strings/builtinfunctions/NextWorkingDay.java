/*
 * Q8. Find the next weekday
 * Practice the problem with a small runnable example.
 */
package Strings.builtinfunctions;
public class NextWorkingDay {
    // Skip Saturday and Sunday while finding the next weekday.
    public static void main(String[] args) {
        java.time.LocalDate day = java.time.LocalDate.of(2026, 12, 25);
        do {
            day = day.plusDays(1);
        } while (day.getDayOfWeek() == java.time.DayOfWeek.SATURDAY
                || day.getDayOfWeek() == java.time.DayOfWeek.SUNDAY);
        System.out.println(day);
    }
}
