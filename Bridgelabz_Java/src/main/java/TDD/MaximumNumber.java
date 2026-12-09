/*
 * Question: Find the largest of three integer values.
 * Input: 12, 30, 18
 * Expected output: 30
 */
package TDD;

public class MaximumNumber {
    // Compare all three inputs and return the greatest value.
    public int findMaximum(int first, int second, int third) {
        return Math.max(first, Math.max(second, third));
    }
}
