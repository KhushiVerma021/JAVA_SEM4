package FA9;
import java.util.*;
public class q2_Reverse_Alt_K_Nodes {
    static class Node {

        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    // Reverse alternate K nodes
    static Node reverseAltK(Node head, int k) {
        if(head==null || k==0) return head;
        Node prev=null,next=null,curr=head;
        int count=0;
        while(curr!=null && count<k){
            next= curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
            count++;
        }
        head.next=curr;
        count=0;
        Node temp= curr;
        while(temp!=null && count<k-1){
            temp= temp.next;
            count++;
        }
        if (temp!= null) {
            temp.next= reverseAltK(temp.next,k);


        }
        return prev;
    }

    // Create Linked List
    static Node createList(int n, Scanner sc) {

        if (n == 0)
            return null;

        Node head = new Node(sc.nextInt());

        Node temp = head;

        for (int i = 1; i < n; i++) {

            temp.next = new Node(sc.nextInt());

            temp = temp.next;
        }

        return head;
    }

    // Print List
    static void printList(Node head) {

        while (head != null) {

            System.out.print(head.data + " ");

            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {

            int n = sc.nextInt();

            Node head = createList(n, sc);

            int k = sc.nextInt();

            head = reverseAltK(head, k);

            printList(head);

        }


        sc.close();
    }
}
