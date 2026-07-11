package FA9;
import java.util.*;
public class q4_Sorted_Intersection_Of_2_LL {
    static class Node {

        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Function to find sorted unique intersection
    public static Node findIntersection(Node head1, Node head2) {
        HashSet<Integer> set1= new HashSet<>();
        TreeSet<Integer> res= new TreeSet<>();
        Node temp=head1;
        while(temp!=null){
            set1.add(temp.data);
            temp= temp.next;
        }
        temp=head2;
        while(temp!=null){
            if(set1.contains(temp.data)){
                res.add(temp.data);
            }
            temp=temp.next;
        }
        Node head=null,tail=null;
        for(int val: res){
            Node newNode= new Node(val);
            if(head==null){
                head=tail=newNode;
            }
            else{
                tail.next=newNode;
                tail= newNode;
            }
        }
        return head;



    }

    // Function to print list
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

        // First linked list
        int n1 = sc.nextInt();

        Node head1 = null;
        Node tail1 = null;

        for (int i = 0; i < n1; i++) {

            int val = sc.nextInt();

            Node newNode = new Node(val);

            if (head1 == null) {
                head1 = tail1 = newNode;
            } else {
                tail1.next = newNode;
                tail1 = newNode;
            }
        }

        // Second linked list
        int n2 = sc.nextInt();

        Node head2 = null;
        Node tail2 = null;

        for (int i = 0; i < n2; i++) {

            int val = sc.nextInt();

            Node newNode = new Node(val);

            if (head2 == null) {
                head2 = tail2 = newNode;
            } else {
                tail2.next = newNode;
                tail2 = newNode;
            }
        }

        Node result = findIntersection(head1, head2);

        printList(result);

        sc.close();
    }
}
