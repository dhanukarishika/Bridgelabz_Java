/*
 * Q10. Implement a private constructor singleton
 * Practice the problem with a small runnable example.
 */
package Constructor.level3;

public class SingletonConfiguration {
    // Initialize object state through constructors and show the result.
    private static final SingletonConfiguration INSTANCE = new SingletonConfiguration();
    private SingletonConfiguration() {
    }
    public static SingletonConfiguration getInstance() {
        return INSTANCE;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(SingletonConfiguration.getInstance() == SingletonConfiguration.getInstance());
    }
}
