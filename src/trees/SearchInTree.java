package trees;

public class SearchInTree {
    static class Node{
        int data;
        Node left, right;
        Node (int data){
            this.data= data;
        }
    }
    static boolean find(Node root, int key){
        if(root==null) return false;
        if(root.data==key) return true;
        return find(root.left, key) || find(root.right, key);
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        root.right.right = new Node(6);
        System.out.print(find(root,3));
    }
}
