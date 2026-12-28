/*
 * Q3. Define and inspect a validation annotation
 * Practice the problem with a small runnable example.
 */
package Annotation;

public class CustomValidationAnnotation {
    // Demonstrate how Java annotation metadata is declared or inspected.
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME) @interface Required {
    }
    static class User {
        @Required String name = "Asha";
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(User.class.getDeclaredFields()[0].isAnnotationPresent(Required.class));
    }
}
