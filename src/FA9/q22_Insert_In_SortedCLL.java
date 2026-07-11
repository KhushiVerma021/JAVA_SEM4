package FA9;

public class q22_Insert_In_SortedCLL {
    static class Node {

        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    // Insert in sorted circular list
    static Node insertSorted(Node head, int data) {
        Node newNode = new Node(data);
        if(head==null){
            newNode.next= newNode;
            return newNode;
        }
        Node curr=head;
        if(data<= head.data){
            while(curr.next!=head){
                curr= curr.next;
            }
            curr.next= newNode;
            newNode.next= head;
            return newNode;
        }
        curr=head;
        while(curr.next!=head && curr.next.data< data){
            curr= curr.next;
        }
        newNode.next= curr.next;
        curr.next= newNode;
        return head;


    }

    // Print circular list
    static void printList(Node head) {

        Node temp = head;

        do{

            System.out.print(temp.data + " ");

            temp = temp.next;

        }while(temp != head);
    }

    public static void main(String[] args) {

        // PDF Example:
        // 1 2 4 5 7
        // insert 6

        Node head = new Node(1);

        head.next = new Node(2);
        head.next.next = new Node(4);
        head.next.next.next = new Node(5);
        head.next.next.next.next = new Node(7);

        // Make circular
        head.next.next.next.next.next = head;

        int x = 6;

        head = insertSorted(head, x);

        printList(head);
    }
}
