package FA7;

public class q12_Add_Two_Numbers_Represented_By_Lists {

    static class Node {

        int data;
        Node next;

        Node(int data) {

            this.data = data;
        }
    }

    // Function to add two linked list numbers
    static Node addListNumbers(Node head1, Node head2) {
        Node dummy= new Node(-1);
        Node temp= dummy;
        int carry=0;
        while(head1!=null || head2!=null || carry!=0){
            int sum=carry;
            if(head1!=null){
                sum+= head1.data;
                head1= head1.next;
            }
            if(head2!=null){
                sum+= head2.data;
                head2= head2.next;
            }
            carry= sum/10;
            temp.next= new Node(sum%10);
            temp= temp.next;
        }
        return dummy.next;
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
        // 4 1 5
        // 5 9 2

        Node head1 = new Node(4);

        head1.next = new Node(1);

        head1.next.next = new Node(5);

        Node head2 = new Node(5);

        head2.next = new Node(9);

        head2.next.next = new Node(2);

        Node ans = addListNumbers(head1, head2);

        printList(ans);
    }
}
