/*
 * Q10. Delete a node by value
 * Practice the problem with a small runnable example.
 */
package LinkedList.Single;

public class DeleteNodeByValue {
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
        int value = 3;
        Node dummy = new Node(0);
        dummy.next = head;
        Node current = dummy;
        while(current.next != null && current.next.value != value) current = current.next;
        if(current.next != null) current.next = current.next.next;
        head = dummy.next;
        display(head);
    }
}
