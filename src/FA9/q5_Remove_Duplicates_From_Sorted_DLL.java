package FA9;
import java.util.*;
public class q5_Remove_Duplicates_From_Sorted_DLL {
    static class Node {

        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    // Function to remove duplicates
    public static Node removeDupsDLL(Node head) {

       if(head==null || head.next==null){
           return head;
       }
       Node curr=head;
       while(curr!=null && curr.next!=null){
           if(curr.data==curr.next.data){
               curr.next=curr.next.next;
               if(curr.next!=null){
                   curr.next.prev=curr;
               }
           }
           else{
               curr=curr.next;
           }
       }
       return head;
    }

    // Function to print DLL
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

        // Input doubly linked list
        for (int i = 0; i < n; i++) {

            int val = sc.nextInt();

            Node newNode = new Node(val);

            if (head == null) {
                head = tail = newNode;
            } else {

                tail.next = newNode;
                newNode.prev = tail;

                tail = newNode;
            }
        }

        // Remove duplicates
        head = removeDupsDLL(head);

        // Print updated list
        printList(head);

        sc.close();
    }
}
