package FA9;

public class q16_Count_Nodes_in_CLL {

    static class Node {

        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    // Count nodes
    static int countNodes(Node head) {

     if(head==null) return 0;
     Node temp=head;
     int count=1;
     while(temp.next!=head){
         temp= temp.next;
         count++;
     }
     return count;
    }

    public static void main(String[] args) {

        // PDF Example:
        // 1 → 2 → 3 → back to 1

        Node head = new Node(1);

        head.next = new Node(2);
        head.next.next = new Node(3);

        // Make circular
        head.next.next.next = head;

        System.out.println(countNodes(head));
    }
}
