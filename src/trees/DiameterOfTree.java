package trees;

public class DiameterOfTree {
    static int diameter=0;
    static class Node{
        char data;
        Node left=null;
        Node right=null;
        Node(char data){
            this.data=data;
        }
    }
    static int height(Node root){
        if(root==null) return 0;
        int left= height(root.left);
        int right= height(root.right);

        diameter= Math.max(diameter, left+right);
        return 1+Math.max(left,right);
    }

    public static void main(String[] args) {
        Node root = new Node('A');
        root.left = new Node('B');
        root.right = new Node('E');

        root.left.left = new Node('C');
        root.left.right = new Node('D');

        root.right.right = new Node('F');
        System.out.print(height(root));
    }

}
