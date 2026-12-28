/*
 * Q3. Write text to a file using buffered I/O
 * Create a temporary file, write lines with BufferedWriter, then clean up.
 */
package FileIO;

public class TextFileWriter {
    // Write lines with a buffer to avoid repeated low-level writes.
    public static void writeLines(java.nio.file.Path path, java.util.List < String > lines) throws java.io.IOException {
        try(java.io.BufferedWriter writer = java.nio.file.Files.newBufferedWriter(path)) {
            for(String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        }
    }
    public static void main(String[] args) throws java.io.IOException {
        java.nio.file.Path path = java.nio.file.Files.createTempFile("java-write-", ".txt");
        try {
            writeLines(path, java.util.Arrays.asList("Hello Java", "Buffered writer"));
            System.out.println(java.nio.file.Files.readString(path));
        } finally {
            java.nio.file.Files.deleteIfExists(path);
        }
    }
}
