/*
 * Q8. Merge two sorted singly linked lists
 * Practice the problem with a small runnable example.
 */
package LinkedList.Single;

public class MergeSortedLinkedLists {
    // Use linked nodes to demonstrate how references control list operations.
    static class Node {
        int value;
        Node next;
        Node(int value) {
            this.value = value;
        }
    }
    static Node build(int...values) {
        Node dummy = new Node(0), last = dummy;
        for(int v : values) {
            last.next = new Node(v);
            last = last.next;
        }
        return dummy.next;
    }
    static void display(Node head) {
        for(Node node = head; node != null; node = node.next) System.out.print(node.value + " ");
        System.out.println();
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        Node head = build(1, 2, 3, 3, 4);
        Node other = build(2, 4, 6);
        Node dummy = new Node(0), tail = dummy;
        Node a = head, b = other;
        while(a != null && b != null) {
            if(a.value <= b.value) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
        }
        tail.next = a != null ? a : b;
        head = dummy.next;
        display(head);
    }
}
