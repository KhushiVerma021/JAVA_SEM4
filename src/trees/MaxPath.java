package trees;

public class MaxPath {
    static class Node{
        int data;
        Node left,right;

        Node(int data){
            this.data=data;
        }
    }
    static int maxSum=Integer.MIN_VALUE;
    static int maxPath(Node root){
        if(root==null) return 0;
        int left= Math.max(0, maxPath(root.left));
        int right= Math.max(0,maxPath(root.right));
        maxSum= Math.max(maxSum, left+right+root.data);
        return root.data+Math.max(left,right);

    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(3);
        root.right = new Node(-2);

        root.left.left = new Node(5);
        root.left.right = new Node(0);

        root.right.right = new Node(2);
        System.out.println(maxPath(root));
}
}






























