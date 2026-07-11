package FA9;
import java.util.*;
public class q12_Rotate_DLL_By_K {
    static class Node {

        int data;
        Node prev, next;

        Node(int data) {
            this.data = data;
        }
    }

    // Rotate DLL by K nodes
    static Node rotateByK(Node head, int k) {
        if(head==null || k==0){
            return head;
        }
        Node tail= head;
        int len=1;
        while(tail.next!=null){
            tail=tail.next;
            len++;
        }
        k=k%len;
        if(k==0) return head;
        Node newTail=head;
        for(int i=0; i<len-k-1; i++){
            newTail= newTail.next;
        }
        Node newHead= newTail.next;
        newTail.next=null;
        tail.next=head;
        head.prev=tail;
        newHead.prev=null;
        return newHead;

    }

    // Create DLL
    static Node createList(int n, Scanner sc) {

        if (n == 0)
            return null;

        Node head = new Node(sc.nextInt());
        Node temp = head;

        for (int i = 1; i < n; i++) {

            Node newNode = new Node(sc.nextInt());

            temp.next = newNode;
            newNode.prev = temp;

            temp = newNode;
        }

        return head;
    }

    // Print DLL
    static void printList(Node head) {

        while (head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {

            int n = sc.nextInt();

            Node head = createList(n, sc);

            int k = sc.nextInt();

            head = rotateByK(head, k);

            printList(head);

            System.out.println();
        }

        sc.close();
    }
}
