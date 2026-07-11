package FA9;

public class q14_Find_Middle_Node {
    static class Node {

        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    // Find middle node
    static int findMiddle(Node head) {

        // Empty list
        if(head==null) return -1;
        Node slow=head, fast=head;
        while(fast!=null && fast.next!=null){
            slow= slow.next;
            fast= fast.next.next;
        }
        return slow.data;
    }

    public static void main(String[] args) {

        // PDF Example:
        // 1 2 3 4 5 6

        Node head = new Node(1);

        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);
        head.next.next.next.next.next = new Node(6);

        System.out.println(findMiddle(head));
    }
}
