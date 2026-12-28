/*
 * Q4. Demonstrate repeatable annotations
 * Practice the problem with a small runnable example.
 */
package Annotation;

public class RepeatableTagAnnotation {
    // Demonstrate how Java annotation metadata is declared or inspected.
    @java.lang.annotation.Repeatable(Tags.class) @interface Tag {
        String value();
    }
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME) @interface Tags {
        Tag[] value();
    }
    @Tag("java") @Tag("annotation") static class Lesson {
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        for(Tag t : Lesson.class.getAnnotationsByType(Tag.class)) System.out.println(t.value());
    }
}
