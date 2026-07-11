package FA7;

public class q9_Check_Palindrome {
    static class Node {

        int data;
        Node next;

        Node(int data) {

            this.data = data;
        }
    }

    // Function to check palindrome
    static int checkPalindrome(Node head){
        if(head==null){
            return 0;
        }
        if (head.next==null){
            return 1;
        }
        Node slow= head, fast=head;
        while(fast!=null && fast.next!=null){
            slow= slow.next;
            fast= fast.next.next;
        }

        Node prev= null, agla= null;
        Node curr=slow;
        while(curr!=null){
            agla= curr.next;
            curr.next= prev;
            prev= curr;
            curr= agla;
        }
        Node first= head;
        Node second= prev;
        while(second!=null){
            if(first.data!=second.data){
                return 0;
            }
            first= first.next;
            second= second.next;
        }
        return 1;

    }

    public static void main(String[] args) {

        // PDF Sample Input:
        // 1 2 1

        Node head = new Node(1);

        head.next = new Node(2);

        head.next.next = new Node(1);

        int ans = checkPalindrome(head);

        System.out.println(ans);
    }
}
