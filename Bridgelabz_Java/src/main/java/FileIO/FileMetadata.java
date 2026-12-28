/*
 * Q10. Display file size and attributes
 * Practice the problem with a small runnable example.
 */
package FileIO;

public class FileMetadata {
    // Demonstrate this operation using the relevant Java API.
    public static void main(String[] args) throws Exception {
        // Run the example with sample input and display the result.
        java.nio.file.Path file = java.nio.file.Files.createTempFile("metadata-", ".txt");
        try {
            java.nio.file.Files.writeString(file, "Metadata");
            System.out.println("Bytes: " + java.nio.file.Files.size(file));
            System.out.println("Readable: " + java.nio.file.Files.isReadable(file));
        } finally {
            java.nio.file.Files.deleteIfExists(file);
        }
    }
}
