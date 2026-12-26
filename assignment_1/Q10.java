package assignment_1;

import java.util.HashSet;

public class Q10 {
    static class Node {
        int val;
        Node prev, next;
        Node(int val) { this.val = val; }
    }

    public static Node removeDuplicates(Node head) {
        if (head == null) return null;
        HashSet<Integer> seen = new HashSet<>();
        Node curr = head;
        while (curr != null) {
            if (seen.contains(curr.val)) {
                Node next = curr.next;
                if (curr.prev != null) curr.prev.next = curr.next;
                if (curr.next != null) curr.next.prev = curr.prev;
                curr = next;
            } else {
                seen.add(curr.val);
                curr = curr.next;
            }
        }
        return head;
    }

    public static void printList(Node head) {
        while (head != null) {
            System.out.print(head.val + (head.next != null ? " <-> " : ""));
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(2);
        Node n4 = new Node(3);
        Node n5 = new Node(1);
        n1.next = n2; n2.prev = n1;
        n2.next = n3; n3.prev = n2;
        n3.next = n4; n4.prev = n3;
        n4.next = n5; n5.prev = n4;

        printList(removeDuplicates(n1));
    }
}
