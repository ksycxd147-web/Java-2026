package assignment_1;

public class Q16 {
    static class Node {
        int val;
        Node next;
        Node(int val) { this.val = val; }
    }

    public static Node[] splitList(Node head) {
        if (head == null) return new Node[]{null, null};
        Node slow = head, fast = head;
        while (fast.next != head && fast.next.next != head) {
            slow = slow.next;
            fast = fast.next.next;
        }
        if (fast.next.next == head) fast = fast.next;

        Node head1 = head;
        Node head2 = slow.next;
        fast.next = head2;
        slow.next = head1;
        return new Node[]{head1, head2};
    }

    public static void printHalf(Node head) {
        if (head == null) return;
        Node curr = head;
        do {
            System.out.print(curr.val + " ");
            curr = curr.next;
        } while (curr != head);
        System.out.println();
    }

    public static void main(String[] args) {
        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        Node n4 = new Node(4);
        n1.next = n2; n2.next = n3; n3.next = n4; n4.next = n1;

        Node[] halves = splitList(n1);
        System.out.print("Half 1: "); printHalf(halves[0]);
        System.out.print("Half 2: "); printHalf(halves[1]);
    }
}
