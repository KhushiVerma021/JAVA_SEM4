package FA9;

public class q20_Swap_TwoNodes_Of_DLL {
    static class Node {

        int data;
        Node prev, next;

        Node(int data) {
            this.data = data;
        }
    }

    // Swap nodes
    static Node swapNodes(Node head, int x, int y) {
        if(head==null || x==y) return head;
        Node nodex=head, nodey=head;
        while(nodex!=null && nodex.data!=x){
            nodex= nodex.next;
        }
        while(nodey!=null && nodey.data!=y){
            nodey= nodey.next;
        }
        if(nodex==null || nodey== null){
            return head;
        }
        // update prev pointers
        if(nodex.prev!=null){
            nodex.prev.next= nodey;
        }
        else{
            head= nodey;
        }

        if(nodey.prev!=null){
            nodey.prev.next= nodex;
        }
        else{
            head= nodex;
        }

        //update next pointers
        if(nodex.next!=null){
            nodex.next.prev= nodey;
        }

        if(nodey.next!=null){
            nodey.next.prev= nodex;
        }

        //swap prev and next pointers

        Node temp= nodex.prev;
        nodex.prev= nodey.prev;
        nodey.prev= temp;
        temp= nodex.next;
        nodex.next= nodey.next;
        nodey.next=temp;
        return head;



    }

    // Print DLL
    static void printList(Node head) {

        while(head != null){

            System.out.print(head.data + " ");

            head = head.next;
        }
    }

    public static void main(String[] args) {

        // PDF Example:
        // 1 2 3 4 5 6
        // swap 3 and 5

        Node head = new Node(1);

        head.next = new Node(2);
        head.next.prev = head;

        head.next.next = new Node(3);
        head.next.next.prev = head.next;

        head.next.next.next = new Node(4);
        head.next.next.next.prev = head.next.next;

        head.next.next.next.next = new Node(5);
        head.next.next.next.next.prev = head.next.next.next;

        head.next.next.next.next.next = new Node(6);
        head.next.next.next.next.next.prev =
                head.next.next.next.next;

        int x = 3;
        int y = 5;

        head = swapNodes(head, x, y);

        printList(head);
    }
}
