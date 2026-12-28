/*
 * Q6. Count lines in a file
 * Practice the problem with a small runnable example.
 */
package FileIO;

public class FileLineCounter {
    // Demonstrate this operation using the relevant Java API.
    public static void main(String[] args) throws Exception {
        // Run the example with sample input and display the result.
        java.nio.file.Path file = java.nio.file.Files.createTempFile("lines-", ".txt");
        try {
            java.nio.file.Files.writeString(file, "one\ntwo\nthree\n");
            try(java.util.stream.Stream < String > lines = java.nio.file.Files.lines(file)) {
                System.out.println(lines.count());
            }
        } finally {
            java.nio.file.Files.deleteIfExists(file);
        }
    }
}
