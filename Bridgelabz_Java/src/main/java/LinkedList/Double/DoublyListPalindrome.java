/*
 * Q10. Check whether a doubly linked list is a palindrome
 * Practice the problem with a small runnable example.
 */
package LinkedList.Double;

public class DoublyListPalindrome {
    // Use linked nodes to demonstrate how references control list operations.
    static class Node {
        int value;
        Node next, prev;
        Node(int value) {
            this.value = value;
        }
    }
    static Node build(int...values) {
        Node head = null, last = null;
        for(int n : values) {
            Node node = new Node(n);
            if(head == null) head = node;
            else {
                last.next = node;
                node.prev = last;
            }
            last = node;
        }
        return head;
    }
    static void display(Node head) {
        for(Node node = head; node != null; node = node.next) System.out.print(node.value + " ");
        System.out.println();
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        Node head = build(1, 2, 3, 2, 1);
        Node left = head, right = head;
        while(right.next != null) right = right.next;
        boolean palindrome = true;
        while(left != null && right != null && left != right && left.prev != right) {
            if(left.value != right.value) palindrome = false;
            left = left.next;
            right = right.prev;
        }
        System.out.println("Palindrome: " + palindrome);
        display(head);
    }
}
