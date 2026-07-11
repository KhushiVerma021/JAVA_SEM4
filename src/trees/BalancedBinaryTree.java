package trees;

public class BalancedBinaryTree {
    static class Node{
        char data;
        Node left, right;
        Node(char data){
            this.data=data;
        }
    }
    static boolean isBalanced(Node root){
        return check(root)!=-1;
    }
    static int check(Node root){
        if(root==null) return 0;
        int left= check(root.left);
        if(left==-1) return -1;
        int right= check(root.right);
        if(right==-1) return -1;
        if(Math.abs(left-right)>1)return -1;
        return 1+ Math.max(left,right);
    }


    public static void main(String[] args) {


        Node root = new Node('A');
        root.left = new Node('B');
        root.right = new Node('E');

        root.left.left = new Node('C');
        root.left.right = new Node('D');

        root.right.right = new Node('F');
        root.right.right.right= new Node('G');
        System.out.println(isBalanced(root));
    }
}
