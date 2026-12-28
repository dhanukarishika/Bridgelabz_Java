/*
 * Q9. Demonstrate default annotation values
 * Practice the problem with a small runnable example.
 */
package Annotation;

public class AnnotationDefaultValues {
    // Demonstrate how Java annotation metadata is declared or inspected.
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME) @interface Version {
        int number() default 1;
    }
    @Version static class Demo {
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(Demo.class.getAnnotation(Version.class).number());
    }
}
