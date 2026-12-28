/*
 * Q4. Demonstrate constructor chaining with this
 * Practice the problem with a small runnable example.
 */
package Constructor.level2;

public class EmployeeProfile {
    // Initialize object state through constructors and show the result.
    String name;
    double salary;
    EmployeeProfile() {
        this("Unknown", 0);
    }
    EmployeeProfile(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(new EmployeeProfile("Ana", 40000).salary);
    }
}
