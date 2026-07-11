package FA9;
import java.util.*;
public class q10_Reaarange_EvenOddNodes_OF_DLL {
    static class Node {

        int data;
        Node prev, next;

        Node(int data) {
            this.data = data;
        }
    }

    // Rearrange DLL
    static Node rearrangeList(Node head) {
        if(head==null|| head.next==null) return head;
        Node evenhead=null,eventail=null,oddhead=null,oddtail=null;
        Node curr= head;
        int pos=1;
        while(curr!=null ){
            if(pos%2==0){
                if(evenhead==null){
                    evenhead=eventail=curr;
                }
                else{
                    eventail.next=curr;
                    curr.prev=eventail;
                    eventail=curr;
                }
            }
            else{
                if(oddhead==null){
                    oddhead=oddtail=curr;
                }
                else{
                    oddtail.next=curr;
                    curr.prev=oddtail;
                    oddtail=curr;
                }
            }
            curr=curr.next;
            pos++;
        }
        if(eventail!=null){
            eventail.next=oddhead;
            oddhead.prev=eventail;
        }
        evenhead.prev=null;
        oddtail.next=null;
        return evenhead;


    }

    // Create DLL
    static Node createList(int n, Scanner sc) {

        if (n == 0)
            return null;

        Node head = new Node(sc.nextInt());
        Node temp = head;

        for (int i = 1; i < n; i++) {

            Node newNode = new Node(sc.nextInt());

            temp.next = newNode;
            newNode.prev = temp;

            temp = newNode;
        }

        return head;
    }

    // Print DLL
    static void printList(Node head) {

        while (head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {

            int n = sc.nextInt();

            Node head = createList(n, sc);

            head = rearrangeList(head);

            printList(head);

            System.out.println();
        }

        sc.close();
    }
}
