/*
 * Q5. Read runtime annotations using reflection
 * Practice the problem with a small runnable example.
 */
package Annotation;

public class RuntimeAnnotationInspector {
    // Demonstrate how Java annotation metadata is declared or inspected.
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME) @interface Label {
        String value();
    }
    @Label("runtime") static class Example {
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(Example.class.getAnnotation(Label.class).value());
    }
}
