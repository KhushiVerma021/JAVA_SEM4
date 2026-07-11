package FA9;
import java.util.*;
public class q6_Split_CLL_n_2_Parts {
    static class Node {

        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Function to split circular linked list
    public static Node splitList(Node head) {
        if(head==null || head.next==head){
            return head;

        }
        Node slow=head;
        Node fast= head;
        while(fast.next!=head && fast.next.next!=head){
            slow= slow.next;
            fast= fast.next.next;
        }
        if(fast.next.next==head){
            fast=fast.next;
        }

        Node head2=slow.next;
        slow.next=head;
        fast.next=head2;
        return head2;

    }

    // Function to print circular list
    static void printCircular(Node head) {

        if (head == null)
            return;

        Node temp = head;

        do {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        while (temp != head);

        System.out.println();
    }

    // Main function
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        // Input nodes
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

        // Make circular
        if (tail != null) {
            tail.next = head;
        }

        // Split list
        Node head2 = splitList(head);

        // Print first half
        printCircular(head);

        // Print second half
        printCircular(head2);

        sc.close();
    }
}
