/*
 * Q9. Construct an object using a builder
 * Practice the problem with a small runnable example.
 */
package Constructor.level3;

public class BuilderPatternDemo {
    // Initialize object state through constructors and show the result.
    String name;
    int units;
    private BuilderPatternDemo(String n, int u) {
        name = n;
        units = u;
    }
    static class Builder {
        String name;
        int units;
        Builder name(String v) {
            name = v;
            return this;
        }
        Builder units(int v) {
            units = v;
            return this;
        }
        BuilderPatternDemo build() {
            return new BuilderPatternDemo(name, units);
        }
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        BuilderPatternDemo item = new Builder().name("Notebook").units(3).build();
        System.out.println(item.name + " " + item.units);
    }
}
