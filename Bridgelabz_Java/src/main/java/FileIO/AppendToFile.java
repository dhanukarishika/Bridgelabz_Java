/*
 * Q8. Append new text to an existing file
 * Practice the problem with a small runnable example.
 */
package FileIO;

public class AppendToFile {
    // Demonstrate this operation using the relevant Java API.
    public static void main(String[] args) throws Exception {
        // Run the example with sample input and display the result.
        java.nio.file.Path file = java.nio.file.Files.createTempFile("append-", ".txt");
        try {
            java.nio.file.Files.writeString(file, "First\n");
            java.nio.file.Files.writeString(file, "Second\n", java.nio.file.StandardOpenOption.APPEND);
            System.out.println(java.nio.file.Files.readString(file));
        } finally {
            java.nio.file.Files.deleteIfExists(file);
        }
    }
}
