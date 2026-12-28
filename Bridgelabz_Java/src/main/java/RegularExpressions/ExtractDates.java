/*
 * Q8. Extract dates using regex matcher
 * Practice the problem with a small runnable example.
 */
package RegularExpressions;

public class ExtractDates {
    // Match text against a regular expression and display the result.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.regex.Matcher matcher = java.util.regex.Pattern.compile("\\b\\d{2}/\\d{2}/\\d{4}\\b").matcher("Dates: 12/01/2026 and 28/12/2026");
        while(matcher.find()) System.out.println(matcher.group());
    }
}
