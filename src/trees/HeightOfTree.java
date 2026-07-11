package trees;
import java.util.*;
//height= Post-Order
public class HeightOfTree {
    static class Node{
        char data;
        Node left,right;

        Node(char data){
            this.data=data;
        }
    }
    static int height(Node root){
        if(root==null) return 0;
        return 1+ Math.max(height(root.left),height(root.right));
    }

    public static void main(String[] args) {
        Node root = new Node('A');
        root.left = new Node('B');
        root.right = new Node('C');

        root.left.left = new Node('D');
        root.left.right = new Node('E');

        root.right.right = new Node('F');
       System.out.print(height(root));
    }
}
