/*
 * Q5. Copy a file with streams
 * Practice the problem with a small runnable example.
 */
package FileIO;

public class FileCopyExample {
    // Demonstrate this operation using the relevant Java API.
    public static void main(String[] args) throws Exception {
        // Run the example with sample input and display the result.
        java.nio.file.Path a = java.nio.file.Files.createTempFile("source-", ".txt"), b = java.nio.file.Files.createTempFile("copy-", ".txt");
        try {
            java.nio.file.Files.writeString(a, "Copy me");
            java.nio.file.Files.copy(a, b, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            System.out.println(java.nio.file.Files.readString(b));
        } finally {
            java.nio.file.Files.deleteIfExists(a);
            java.nio.file.Files.deleteIfExists(b);
        }
    }
}
