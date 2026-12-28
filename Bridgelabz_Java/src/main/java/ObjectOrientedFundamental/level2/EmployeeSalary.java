/*
 * Q8. Calculate annual salary using methods
 * Practice the problem with a small runnable example.
 */
package ObjectOrientedFundamental.level2;

public class EmployeeSalary {
    // Store related data in an object and operate on it through methods.
    double monthly;
    EmployeeSalary(double monthly) {
        this.monthly = monthly;
    }
    double annual() {
        return 12 * monthly;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(new EmployeeSalary(45000).annual());
    }
}
