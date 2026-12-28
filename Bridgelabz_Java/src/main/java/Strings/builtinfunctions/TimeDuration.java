/*
 * Q9. Calculate minutes between two times
 * Practice the problem with a small runnable example.
 */
package Strings.builtinfunctions;
public class TimeDuration {
    // Convert the difference between two times into minutes.
    public static void main(String[] args) {
        java.time.LocalTime start = java.time.LocalTime.of(9, 15);
        java.time.LocalTime end = java.time.LocalTime.of(11, 45);
        System.out.println(java.time.Duration.between(start, end).toMinutes());
    }
}
