/*
 * Q10. Compute results from constructor-initialized marks
 * Practice the problem with a small runnable example.
 */
package Constructor.level2;

public class StudentResult {
    // Initialize object state through constructors and show the result.
    int[] marks;
    StudentResult(int...marks) {
        this.marks = marks.clone();
    }
    double average() {
        return java.util.Arrays.stream(marks).average().orElse(0);
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(new StudentResult(80, 90, 100).average());
    }
}
