package LinkedList;

public class InsertAtStartAndEnd {
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data= data;
            this.next=null;
        }
    }
    public static void display(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data+"  ");
            temp= temp.next;
        }
        System.out.println();
    }
    public static Node InsertAtStart(Node head, Node newNode){
        newNode.next= head;
        head= newNode;
        return newNode;

    }
    public static Node InsertAtEnd(Node head, Node newNode){
        if(head==null) return null;
        Node temp= head;
        while(temp.next!=null){
            temp= temp.next;
        }
        temp.next= newNode;
        return head;
    }

    public static void main(String[] args) {
        Node a= new Node(1);
        Node b= new Node(2);
        Node c= new Node(3);
        Node d= new Node(4);
        Node e= new Node(5);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        Node newNode1= new Node(10);
        a=InsertAtStart(a,newNode1);
        display(a);
        Node newNode2= new Node(20);
        a= InsertAtEnd(a,newNode2);
        display(a);
    }
}
