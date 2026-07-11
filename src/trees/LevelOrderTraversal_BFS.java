package trees;
import java.util.*;
//BFS= queue : Breadth First
//DFS= stack
public class LevelOrderTraversal_BFS {
    static class Node{
        char data;
        Node left,right;
        Node(char data){
            this.data= data;

        }
    }
    static void levelOrder(Node root){
        Queue<Node> q= new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            Node curr= q.poll();

            System.out.print(curr.data+" ");
            if(curr.left!=null) q.add(curr.left);
            if(curr.right!=null) q.add(curr.right);
        }
    }

    public static void main(String[] args) {
        Node root = new Node('A');
        root.left = new Node('B');
        root.right = new Node('C');

        root.left.left = new Node('D');
        root.left.right = new Node('E');

        root.right.right = new Node('F');
        levelOrder(root);

    }

}
