/*
 * Q6. Model issuing and returning books
 * Practice the problem with a small runnable example.
 */
package ObjectOrientedFundamental.level2;

public class LibraryIssue {
    // Store related data in an object and operate on it through methods.
    boolean issued;
    void issue() {
        if(issued) throw new IllegalStateException("Already issued");
        issued = true;
    }
    void returnBook() {
        issued = false;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        LibraryIssue book = new LibraryIssue();
        book.issue();
        System.out.println(book.issued);
        book.returnBook();
    }
}
