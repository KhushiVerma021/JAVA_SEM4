package FA9;

public class q21_Find_MergePoint_OFLL {
        static class Node {

            int data;
            Node next;

            Node(int data) {
                this.data = data;
            }
        }

        // Find merge point
        static Node findMergePoint(Node head1, Node head2) {

            if(head1==null || head2==null){
                return null;
            }
            Node p1= head1;
            Node p2= head2;
            while(p1!=p2){
                if(p1==null){
                    p1= head2;
                }
                else{
                    p1= p1.next;
                }
                if(p2==null){
                    p2= head1;
                }
                else{
                    p2= p2.next;
                }
            }
            return p1;
        }

        // Print merged part
        static void printList(Node head){

            while(head != null){

                System.out.print(head.data + " ");

                head = head.next;
            }
        }

        public static void main(String[] args) {

            // PDF Example:
            // First List:
            // 1 2 3 4 5 6

            Node head1 = new Node(1);

            head1.next = new Node(2);
            head1.next.next = new Node(3);
            head1.next.next.next = new Node(4);
            head1.next.next.next.next = new Node(5);
            head1.next.next.next.next.next = new Node(6);

            // Second List:
            // 11 12 13

            Node head2 = new Node(11);

            head2.next = new Node(12);
            head2.next.next = new Node(13);

            // Merge at node 4
            head2.next.next.next = head1.next.next.next;

            Node ans = findMergePoint(head1, head2);
            if(ans != null)
                printList(ans);
        }


}
