package FA9;

public class q15_Special_Employee {
    static class Node {

        String data;
        Node next;

        Node(String data) {
            this.data = data;
        }
    }

    // Find special employee
    static Node specialEmployee(Node head) {
        if(head==null) return head;
        Node slow= head, fast=head;
        while(fast!=null && fast.next!=null){
            slow= slow.next;
            fast= fast.next.next;
            if(slow==fast){
                slow= head;
                while(slow!=fast){
                    slow= slow.next;
                    fast= fast.next;
                }
                return slow;
            }
        }
        return null;

    }

    public static void main(String[] args) {

        // PDF Example

        Node head = new Node("Rajesh");

        head.next = new Node("Shivam");
        head.next.next = new Node("Aman");
        head.next.next.next = new Node("Karan");
        head.next.next.next.next = new Node("Seema");

        // Seema points to Aman
        head.next.next.next.next.next = head.next.next;

        Node ans = specialEmployee(head);

        if(ans != null)
            System.out.println(ans.data);

        else
            System.out.println("-1");
    }
}
