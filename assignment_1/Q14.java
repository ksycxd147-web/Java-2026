package assignment_1;

public class Q14 {
    static class Node {
        int val;
        Node next;
        Node(int val) { this.val = val; }
    }

    public static Node deleteAtPosition(Node head, int pos) {
        if (head == null || pos < 0) return head;
        if (pos == 0) {
            if (head.next == head) return null;
            Node tail = head;
            while (tail.next != head) tail = tail.next;
            head = head.next;
            tail.next = head;
            return head;
        }
        Node curr = head;
        for (int i = 0; i < pos - 1; i++) {
            if (curr.next == head) return head;
            curr = curr.next;
        }
        if (curr.next == head) return head;
        curr.next = curr.next.next;
        return head;
    }

    public static void printCircular(Node head, int count) {
        Node curr = head;
        for (int i = 0; i < count && curr != null; i++) {
            System.out.print(curr.val + (i < count - 1 ? " -> " : ""));
            curr = curr.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Node n1 = new Node(10);
        Node n2 = new Node(20);
        Node n3 = new Node(30);
        Node n4 = new Node(40);
        n1.next = n2; n2.next = n3; n3.next = n4; n4.next = n1;

        n1 = deleteAtPosition(n1, 1);
        printCircular(n1, 3);
    }
}
