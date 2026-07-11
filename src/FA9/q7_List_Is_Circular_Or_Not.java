package FA9;
import java.util.*;
public class q7_List_Is_Circular_Or_Not {
    static class Node {

        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    // Check Circular List
    static int isCircular(Node head) {

        if(head==null) return 1;
        Node slow= head, fast= head;
        while(fast!=null && fast.next!=null){
            slow= slow.next;
            fast= fast.next.next;
            if(slow==fast){
                Node temp= slow.next;
                while(temp!=slow && temp!=head){
                    temp= temp.next;
                }
                if(temp==head){
                    return 1;
                }
                else return 0;
            }
        }
        return 0;

    }

    // Create Linked List
    static Node createList(int n, Scanner sc, int pos) {

        if(n == 0)
            return null;

        Node head = new Node(sc.nextInt());

        Node temp = head;

        ArrayList<Node> list = new ArrayList<>();

        list.add(head);

        for(int i = 1; i < n; i++){

            Node newNode = new Node(sc.nextInt());

            temp.next = newNode;

            temp = temp.next;

            list.add(temp);
        }

        // Make Circular
        if(pos >= 0 && pos < n){

            temp.next = list.get(pos);
        }

        return head;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while(T-- > 0){

            int n = sc.nextInt();

            int pos;

            Node head;

            if(n == 0){

                head = null;
            }

            else{

                pos = -1;

                int[] arr = new int[n];

                for(int i = 0; i < n; i++){
                    arr[i] = sc.nextInt();
                }

                pos = sc.nextInt();

                head = new Node(arr[0]);

                Node temp = head;

                ArrayList<Node> list = new ArrayList<>();

                list.add(head);

                for(int i = 1; i < n; i++){

                    Node newNode = new Node(arr[i]);

                    temp.next = newNode;

                    temp = temp.next;

                    list.add(temp);
                }

                // Make Circular
                if(pos >= 0 && pos < n){

                    temp.next = list.get(pos);
                }
            }

            System.out.println(isCircular(head));
        }

        sc.close();
    }
}
