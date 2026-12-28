/*
 * Q6. Store and display student object fields
 * Practice the problem with a small runnable example.
 */
package ObjectOrientedFundamental.level1;

public class StudentProfile {
    // Store related data in an object and operate on it through methods.
    String name;
    int roll;
    StudentProfile(String name, int roll) {
        this.name = name;
        this.roll = roll;
    }
    String details() {
        return name + " #" + roll;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(new StudentProfile("Asha", 10).details());
    }
}
