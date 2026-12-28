/*
 * Q9. List files inside a directory
 * Practice the problem with a small runnable example.
 */
package FileIO;

public class DirectoryLister {
    // Demonstrate this operation using the relevant Java API.
    public static void main(String[] args) throws Exception {
        // Run the example with sample input and display the result.
        java.nio.file.Path folder = java.nio.file.Files.createTempDirectory("example-folder-");
        try {
            java.nio.file.Files.createFile(folder.resolve("demo.txt"));
            try(java.util.stream.Stream < java.nio.file.Path > files = java.nio.file.Files.list(folder)) {
                files.forEach(p -> System.out.println(p.getFileName()));
            }
        } finally {
            java.nio.file.Files.deleteIfExists(folder.resolve("demo.txt"));
            java.nio.file.Files.deleteIfExists(folder);
        }
    }
}
