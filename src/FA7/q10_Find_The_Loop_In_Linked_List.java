package FA7;

public class q10_Find_The_Loop_In_Linked_List {
    static class Node {

        int data;
        Node next;

        Node(int data) {

            this.data = data;
        }
    }

    // Function to count nodes in loop
    static int loopInList(Node head){
        if(head==null){
            return 0;
        }
        Node slow= head;
         Node fast= head;
         while(fast!=null && fast.next!=null){
             slow= slow.next;
             fast=fast.next.next;
             if(slow== fast){
                 int count=1;
                 Node temp= slow.next;
                 while(slow!=temp){
                     temp= temp.next;
                     count++;
                 }
                 return count;
             }
         }
         return 0;
    }

    public static void main(String[] args) {

        // PDF Sample Input:
        // 5 4 9 3 10 2 6 7
        // Loop starts at index 2

        Node head = new Node(5);

        head.next = new Node(4);

        head.next.next = new Node(9);

        head.next.next.next = new Node(3);

        head.next.next.next.next = new Node(10);

        head.next.next.next.next.next = new Node(2);

        head.next.next.next.next.next.next = new Node(6);

        head.next.next.next.next.next.next.next = new Node(7);

        // Creating loop
        head.next.next.next.next.next.next.next.next = head.next.next;

        int ans = loopInList(head);

        System.out.println(ans);
    }
}
