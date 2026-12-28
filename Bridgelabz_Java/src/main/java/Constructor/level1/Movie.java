/*
 * Q10. Initialize a movie using default and parameterized constructors
 * Practice the problem with a small runnable example.
 */
package Constructor.level1;

public class Movie {
    // Initialize object state through constructors and show the result.
    String title;
    int duration;
    Movie() {
        this("Untitled", 0);
    }
    Movie(String title, int duration) {
        this.title = title;
        this.duration = duration;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(new Movie("Example", 120).title);
    }
}
