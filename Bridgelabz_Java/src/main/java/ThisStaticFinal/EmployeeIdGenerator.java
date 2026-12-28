/*
 * Q10. Generate IDs using static state
 * Practice the problem with a small runnable example.
 */
package ThisStaticFinal;

public class EmployeeIdGenerator {
    // Demonstrate this operation using the relevant Java API.
    private static int nextId = 100;
    final int id;
    EmployeeIdGenerator() {
        id = ++ nextId;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(new EmployeeIdGenerator().id);
        System.out.println(new EmployeeIdGenerator().id);
    }
}
