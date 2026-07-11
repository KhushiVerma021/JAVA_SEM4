package FA9;
import java.util.*;
public class q1_Rotate_A_Linked_List {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    public static Node rotateList(Node head, int k){
        if(head==null || k==0) return head;
        Node tail=head;
        int len=1;
        while(tail.next!=null){
            len++;
            tail=tail.next;
        }
        if(k>=len){
            return head;

        }
        Node newTail=head;
        for(int i=1; i<k; i++){
            newTail= newTail.next;
        }
        Node newHead= newTail.next;
        newTail.next=null;
        tail.next=head;
        return newHead;


    }

    static void printList(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    // Main function
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        // Input linked list
        for (int i = 0; i < n; i++) {

            int val = sc.nextInt();

            Node newNode = new Node(val);

            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        int k = sc.nextInt();

        // Rotate list
        head = rotateList(head, k);

        // Print rotated list
        printList(head);

        sc.close();
    }
}
