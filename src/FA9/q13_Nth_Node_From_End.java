package FA9;

public class q13_Nth_Node_From_End {
    static class Node {

        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    // Find nth node from end
    static Node findNLast(Node head, int n) {
//        if(head==null) return -1;
//        Node first=head, second=head;
//        for(int i=0; i<n; i++){
//            if(first.next==null){
//                return first.dat\//                ;
//            }
//            first= first.next;
//        }
//        while(first!=null){
//            first= first.next;
//            second= second.next;
//        }
//        return second.data;
        if(head==null) return null;
        Node temp=head;
        int len=1;
        while(temp.next!=null){
            temp= temp.next;
            len++;
        }
        if(n>len) return temp;
        temp=head;
        for(int i=0; i<len-n; i++){
            temp= temp.next;
        }
        return temp;

    }

    public static void main(String[] args) {

        // PDF Example:
        // 1 2 3 4 5
        // n = 2

        Node head = new Node(1);

        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        int n = 2;

        //System.out.println(findNLast(head, n));
        System.out.println(findNLast(head, n).data);

    }
}
