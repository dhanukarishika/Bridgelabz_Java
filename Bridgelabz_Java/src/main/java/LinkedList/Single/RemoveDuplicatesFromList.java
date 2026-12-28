/*
 * Q7. Remove duplicates from a singly linked list
 * Practice the problem with a small runnable example.
 */
package LinkedList.Single;

public class RemoveDuplicatesFromList {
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
        java.util.Set < Integer > seen = new java.util.HashSet <> ();
        Node dummy = new Node(0);
        dummy.next = head;
        Node prev = dummy, cur = head;
        while(cur != null) {
            if(! seen.add(cur.value)) prev.next = cur.next;
            else prev = cur;
            cur = cur.next;
        }
        head = dummy.next;
        display(head);
    }
}
