package trees;

public class MaximumElement {
    static class Node{
        int data;
        Node left,right;

        Node(int data){
            this.data=data;
        }
    }
    static int findMax(Node root){
        if(root==null) return Integer.MIN_VALUE;
        return Math.max(root.data,Math.max(findMax(root.left), findMax(root.right)));
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(3);
        root.right = new Node(-2);

        root.left.left = new Node(5);
        root.left.right = new Node(0);

        root.right.right = new Node(2);
        System.out.println(findMax(root));
    }
}
