package FA9;
import java.util.*;
public class q17_Print_Nodes_At_Odd_Levels_In_BT {
    static class Node {

        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    // Print odd level nodes
    static void printOdd(Node root) {
        if(root==null) return;
        Queue<Node> q= new LinkedList<>();
        q.add(root);
        int lvl=1;
        while(!q.isEmpty()){
            int size= q.size();
            for(int i=0; i<size; i++){
                Node curr= q.poll();
                if(lvl%2==1){
                    System.out.print(curr.data+" ");
                }
                if(curr.left!=null){
                    q.add(curr.left);
                }
                if(curr.right!=null){
                    q.add(curr.right);
                }
            }
            lvl++;

        }
    }

    public static void main(String[] args) {

        // PDF Example:
        // 1 2 3 4 5 6

        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        root.right.left = new Node(6);

        printOdd(root);
    }
}
