/*
 * Q9. Solve the Josephus elimination problem
 * Practice the problem with a small runnable example.
 */
package LinkedList.Circular;

public class JosephusProblem {
    // Use linked nodes to demonstrate how references control list operations.
    static class Node {
        int value;
        Node next;
        Node(int value) {
            this.value = value;
        }
    }
    static Node build(int...values) {
        Node head = null, tail = null;
        for(int v : values) {
            Node node = new Node(v);
            if(head == null) head = node;
            else tail.next = node;
            tail = node;
        }
        tail.next = head;
        return head;
    }
    static void display(Node head) {
        Node node = head;
        do {
            System.out.print(node.value + " ");
            node = node.next;
        }
        while(node != head);
        System.out.println();
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        Node head = build(1, 2, 3, 4, 5);
        int k = 2;
        Node previous = head;
        while(previous.next != head) previous = previous.next;
        Node current = head;
        while(current.next != current) {
            for(int i = 1; i < k; i++) {
                previous = current;
                current = current.next;
            }
            previous.next = current.next;
            current = current.next;
        }
        head = current;
        System.out.println("Survivor: " + head.value);
        display(head);
    }
}
