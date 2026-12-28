/*
 * Q4. Read lines from a text file
 * Practice the problem with a small runnable example.
 */
package FileIO;

public class TextFileReader {
    // Demonstrate this operation using the relevant Java API.
    public static void main(String[] args) throws Exception {
        // Run the example with sample input and display the result.
        java.nio.file.Path path = java.nio.file.Files.createTempFile("java-read-", ".txt");
        try {
            java.nio.file.Files.writeString(path, "First\nSecond\n");
            try(java.io.BufferedReader reader = java.nio.file.Files.newBufferedReader(path)) {
                String line;
                while((line = reader.readLine()) != null) System.out.println(line);
            }
        } finally {
            java.nio.file.Files.deleteIfExists(path);
        }
    }
}
