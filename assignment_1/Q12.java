package assignment_1;

public class Q12 {
    static class Node {
        int val;
        Node prev, next;
        Node(int val) { this.val = val; }
    }

    public static int search(Node head, int target) {
        int idx = 0;
        Node curr = head;
        while (curr != null) {
            if (curr.val == target) return idx;
            curr = curr.next;
            idx++;
        }
        return -1;
    }

    public static void main(String[] args) {
        Node n1 = new Node(5);
        Node n2 = new Node(10);
        Node n3 = new Node(15);
        n1.next = n2; n2.prev = n1;
        n2.next = n3; n3.prev = n2;

        System.out.println("Position of 15: " + search(n1, 15));
        System.out.println("Position of 99: " + search(n1, 99));
    }
}
