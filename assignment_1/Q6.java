package assignment_1;

public class Q6 {
    static class Node {
        int val;
        Node next;
        Node(int val) { this.val = val; }
    }

    public static Node rotateRight(Node head, int k) {
        if (head == null || head.next == null || k == 0) return head;
        int len = 1;
        Node tail = head;
        while (tail.next != null) {
            tail = tail.next;
            len++;
        }
        k %= len;
        if (k == 0) return head;

        tail.next = head;
        int steps = len - k;
        Node newTail = head;
        for (int i = 1; i < steps; i++) newTail = newTail.next;
        Node newHead = newTail.next;
        newTail.next = null;
        return newHead;
    }

    public static void printList(Node head) {
        while (head != null) {
            System.out.print(head.val + (head.next != null ? " -> " : ""));
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        System.out.print("Original: ");
        printList(head);
        head = rotateRight(head, 2);
        System.out.print("Rotated:  ");
        printList(head);
    }
}
