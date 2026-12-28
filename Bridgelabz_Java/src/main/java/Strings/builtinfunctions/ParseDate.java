/*
 * Q10. Parse a date using a formatter
 * Practice the problem with a small runnable example.
 */
package Strings.builtinfunctions;
public class ParseDate {
    // Parse a date that uses a day-month-year pattern.
    public static void main(String[] args) {
        java.time.format.DateTimeFormatter format =
                java.time.format.DateTimeFormatter.ofPattern("dd-MM-uuuu");
        System.out.println(java.time.LocalDate.parse("28-12-2026", format));
    }
}
