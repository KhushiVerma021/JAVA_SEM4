package FA7;

public class q13_Delete_A_Node_In_Linked_List {
    static class Node {

        int data;
        Node next;

        Node(int data) {

            this.data = data;
        }
    }

    // Function to delete given node
    static void deleteNode(Node n1) {

      if(n1==null || n1.next== null) return;
      n1.data= n1.next.data;
      n1.next= n1.next.next;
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
        // 1 5 6 8
        // Delete node at position 2 after head => 6

        Node head = new Node(1);

        head.next = new Node(5);

        head.next.next = new Node(6);

        head.next.next.next = new Node(8);

        // Delete node with value 6
        deleteNode(head.next.next);

        printList(head);
    }
}
