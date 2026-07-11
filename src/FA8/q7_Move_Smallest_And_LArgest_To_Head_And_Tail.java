package FA8;

public class q7_Move_Smallest_And_LArgest_To_Head_And_Tail {
    static class Node {

        int data;
        Node next;

        Node(int data) {

            this.data = data;
        }
    }

    // Function to move smallest to head and largest to tail
    static Node shiftSmallLarge(Node head) {
        if(head==null || head.next==null){
            return head;

        }
        int min= head.data;
        int max= head.data;
        Node temp= head;
        while(temp!=null){
            if(temp.data<min){
                min= temp.data;
            }
            else if(temp.data>max){
                max= temp.data;
            }
            temp= temp.next;
        }

        Node dummy= new Node(-1);
        Node tail= dummy;
        tail.next= new Node(min);
        tail= tail.next;

        temp= head;
        while(temp!=null){
            if(temp.data!=min && temp.data!=max){
                tail.next= new Node(temp.data);
                tail= tail.next;
            }
            temp= temp.next;
        }
        tail.next= new Node(max);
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
        // 12 8 6 20 1 50 16

        Node head = new Node(12);

        head.next = new Node(8);
        head.next.next = new Node(6);
        head.next.next.next = new Node(20);
        head.next.next.next.next = new Node(1);
        head.next.next.next.next.next = new Node(50);
        head.next.next.next.next.next.next = new Node(16);

        head = shiftSmallLarge(head);

        printList(head);
    }
}
