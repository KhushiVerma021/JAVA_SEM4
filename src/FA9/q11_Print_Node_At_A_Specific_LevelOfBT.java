package FA9;
import java.util.*;

public class q11_Print_Node_At_A_Specific_LevelOfBT {
    static class Node{
        int data;
        Node left, right;
        Node(int data){
            this.data=data;
        }
    }
    public static void printlevel(Node root, int level){
        if(root==null) return;
        Queue<Node> q= new LinkedList<>();
        q.add(root);
        int lvl=0;
        while(!q.isEmpty()) {
            int size = q.size();
            if (level == lvl) {
                for (int i = 0; i < size; i++) {
                    System.out.print(q.poll().data+" ");

                }
                return;
            }
            for(int i=0; i<size; i++){
                Node curr= q.poll();
                if(curr.left!=null){
                    q.add(curr.left);
                }
                if(curr.right!=null){
                    q.add(curr.right);
                }
            }
            lvl++;
        }
        System.out.println("-1");
    }

    public static void main(String[] args) {
        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        root.right.left = new Node(6);
        root.right.right = new Node(7);

        int level = 2;

        printlevel(root, level);
    }
}
