/*
 * Q7. Traverse a doubly linked list in both directions
 * Practice the problem with a small runnable example.
 */
package LinkedList.Double;

public class DoublyListTraversal {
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
        Node tail = head;
        while(tail.next != null) tail = tail.next;
        System.out.print("Reverse: ");
        for(Node n = tail; n != null; n = n.prev) System.out.print(n.value + " ");
        System.out.println();
        display(head);
    }
}
