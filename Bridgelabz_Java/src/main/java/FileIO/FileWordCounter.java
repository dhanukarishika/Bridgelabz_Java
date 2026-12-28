/*
 * Q7. Count words in a file
 * Practice the problem with a small runnable example.
 */
package FileIO;

public class FileWordCounter {
    // Demonstrate this operation using the relevant Java API.
    public static void main(String[] args) throws Exception {
        // Run the example with sample input and display the result.
        java.nio.file.Path file = java.nio.file.Files.createTempFile("words-", ".txt");
        try {
            java.nio.file.Files.writeString(file, "Java makes file handling simple");
            String input = java.nio.file.Files.readString(file).trim();
            System.out.println(input.isEmpty() ? 0 : input.split("\\s+").length);
        } finally {
            java.nio.file.Files.deleteIfExists(file);
        }
    }
}
