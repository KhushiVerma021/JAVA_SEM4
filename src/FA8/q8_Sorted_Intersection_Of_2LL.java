package FA8;
import java.util.*;
public class q8_Sorted_Intersection_Of_2LL {
    static class Node {

        int data;
        Node next;

        Node(int data) {

            this.data = data;
        }
    }

    // Function to find sorted intersection
    static Node findIntersection(Node head1, Node head2) {
        HashSet<Integer> set= new HashSet<>();
        TreeSet<Integer> ans= new TreeSet<>();
        Node temp1= head1;
        while(temp1!=null){
            set.add(temp1.data);
            temp1= temp1.next;
        }
        Node temp2= head2;
        while(temp2!=null){
            if(set.contains(temp2.data)){
                ans.add(temp2.data);
            }
            temp2= temp2.next;
        }
        Node dummy= new Node(-1);
        Node temp= dummy;
        for(int val: ans){
           temp.next= new Node(val);
           temp= temp.next;
        }
        return dummy.next;



    }

    // Function to print linked list
    static void printList(Node head) {

        Node temp = head;

        while (temp != null) {

            System.out.print(temp.data + " ");

            temp = temp.next;
        }
    }

    public static void main(String[] args) {

        // PDF Sample Input:
        // 7 1 2 3 4 5
        // 2 4 6 8

        Node head1 = new Node(7);

        head1.next = new Node(1);
        head1.next.next = new Node(2);
        head1.next.next.next = new Node(3);
        head1.next.next.next.next = new Node(4);
        head1.next.next.next.next.next = new Node(5);

        Node head2 = new Node(2);

        head2.next = new Node(4);
        head2.next.next = new Node(6);
        head2.next.next.next = new Node(8);

        Node ans = findIntersection(head1, head2);

        printList(ans);
    }
}
