package FA7;

public class q7_Copy_FIrstList_To_SecondList {
    static class Node {

        int data;
        Node next;

        Node(int data) {

            this.data = data;
        }
    }

    // Function to copy linked list
    static Node copyList(Node head) {
        if(head==null) return null;
        Node temp1= head.next;
        Node newNode= new Node(head.data);
        Node temp2= newNode;
        while(temp1!=null){
            temp2.next= new Node(temp1.data);
            temp1= temp1.next;
            temp2= temp2.next;

        }
        return newNode;

    }

    // Function to print list
    static void printList(Node head) {

        Node temp = head;

        while (temp != null) {

            System.out.print(temp.data + " ");

            temp = temp.next;
        }
    }

    public static void main(String[] args) {

        // PDF Sample Input:
        // 1 2 3 4 5

        Node head = new Node(1);

        head.next = new Node(2);

        head.next.next = new Node(3);

        head.next.next.next = new Node(4);

        head.next.next.next.next = new Node(5);

        Node copiedList = copyList(head);

        printList(copiedList);
    }
}
