/*
 * Q6. Detect a linked list cycle
 * Practice the problem with a small runnable example.
 */
package LinkedList.Single;

public class DetectCycle {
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
        Node tail = head;
        while(tail.next != null) tail = tail.next;
        tail.next = head.next;
        Node slow = head, fast = head;
        boolean cycle = false;
        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast) {
                cycle = true;
                break;
            }
        }
        System.out.println("Cycle: " + cycle);
        tail.next = null;
        display(head);
    }
}
