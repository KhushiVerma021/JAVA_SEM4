package FA7;

public class q6_Print_List {
    static class Node {

        int data;
        Node next;

        Node(int data) {

            this.data = data;
        }
    }

    // Function to print forward
    static void forwardPrint(Node head) {
        if(head== null) return;
        Node temp= head;
        while(temp!=null){
            System.out.print(temp.data+"-");
            temp= temp.next;
        }
        System.out.println();

    }

    // Function to print backward
    static void backwardPrint(Node head) {
        if(head==null) return;
        backwardPrint(head.next);
        System.out.print(head.data+"-");

    }

    public static void main(String[] args) {

        // PDF Sample Input:
        // 1 2 3

        Node head = new Node(1);

        head.next = new Node(2);

        head.next.next = new Node(3);

        forwardPrint(head);

        backwardPrint(head);
    }
}
