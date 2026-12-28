/*
 * Q8. Count created student objects with static
 * Practice the problem with a small runnable example.
 */
package ThisStaticFinal;

public class StudentCounter {
    // Demonstrate this operation using the relevant Java API.
    static int count;
    StudentCounter() {
        count++;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        new StudentCounter();
        new StudentCounter();
        System.out.println(StudentCounter.count);
    }
}
