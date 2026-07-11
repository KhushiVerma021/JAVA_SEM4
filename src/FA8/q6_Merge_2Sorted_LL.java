package FA8;

public class q6_Merge_2Sorted_LL {
    static class Node {

        int data;
        Node next;

        Node(int data) {

            this.data = data;
        }
    }

    // Function to merge two sorted linked lists
    static Node mergeLists(Node head1, Node head2) {
        Node dummy= new Node(-1);
        Node temp= dummy;
        while(head1!=null && head2!=null){
            if(head1.data<head2.data){
                temp.next= head1;
                head1= head1.next;
            }
            else{
                temp.next= head2;
                head2= head2.next;
            }
            temp= temp.next;
        }
        if(head1!=null){
            temp.next= head1;
        }
        if(head2!=null){
            temp.next= head2;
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
        // 1 3 5 7
        // 2 4 6

        Node head1 = new Node(1);

        head1.next = new Node(3);
        head1.next.next = new Node(5);
        head1.next.next.next = new Node(7);

        Node head2 = new Node(2);

        head2.next = new Node(4);
        head2.next.next = new Node(6);

        Node ans = mergeLists(head1, head2);

        printList(ans);
    }
}
