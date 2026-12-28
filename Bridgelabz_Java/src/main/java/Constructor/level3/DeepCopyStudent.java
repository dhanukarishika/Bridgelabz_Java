/*
 * Q6. Perform a deep copy in a copy constructor
 * Practice the problem with a small runnable example.
 */
package Constructor.level3;

public class DeepCopyStudent {
    // Initialize object state through constructors and show the result.
    private final int[] marks;
    DeepCopyStudent(int[] marks) {
        this.marks = marks.clone();
    }
    DeepCopyStudent(DeepCopyStudent other) {
        this(other.marks);
    }
    int[] getMarks() {
        return marks.clone();
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        DeepCopyStudent first = new DeepCopyStudent(new int[] {
            8, 9
        });
        DeepCopyStudent copy = new DeepCopyStudent(first);
        System.out.println(java.util.Arrays.toString(copy.getMarks()));
    }
}
