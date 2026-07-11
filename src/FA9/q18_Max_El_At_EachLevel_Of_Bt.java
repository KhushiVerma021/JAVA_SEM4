package FA9;
import java.util.*;
public class q18_Max_El_At_EachLevel_Of_Bt {
    static class Node {

        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    // Print maximum at each level
    static void printLevelWiseMax(Node root) {
        if(root==null) return;
        Queue<Node> q= new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int size= q.size();
            int max= Integer.MIN_VALUE;
            for(int i=0; i<size; i++){
                Node curr=q.poll();
                max= Math.max(curr.data, max);
                if(curr.left!=null){
                    q.add(curr.left);
                }
                if(curr.right!=null){
                    q.add(curr.right);
                }
            }
            System.out.println(max);
        }


    }

    public static void main(String[] args) {

        // PDF Example:
        // 1 2 3 4 6 5

        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(6);

        root.right.right = new Node(5);

        printLevelWiseMax(root);
    }
}
