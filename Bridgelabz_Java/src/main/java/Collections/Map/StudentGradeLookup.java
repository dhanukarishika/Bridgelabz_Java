/*
 * Q8. Look up student marks using a map
 * Practice the problem with a small runnable example.
 */
package Collections.Map;

public class StudentGradeLookup {
    // Use map keys to locate, group, or count values efficiently.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.Map < String, Integer > grades = new java.util.HashMap <> ();
        grades.put("Riya", 92);
        grades.put("Sam", 86);
        System.out.println(grades.getOrDefault("Riya", 0));
    }
}
