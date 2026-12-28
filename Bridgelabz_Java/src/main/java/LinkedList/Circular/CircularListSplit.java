/*
 * Q10. Split a circular list into two halves
 * Practice the problem with a small runnable example.
 */
package LinkedList.Circular;

public class CircularListSplit {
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
        Node slow = head, fast = head;
        while(fast.next != head && fast.next.next != head) {
            slow = slow.next;
            fast = fast.next.next;
        }
        if(fast.next.next == head) fast = fast.next;
        Node second = slow.next;
        slow.next = head;
        fast.next = second;
        System.out.println("Second half starts: " + second.value);
        display(head);
    }
}
