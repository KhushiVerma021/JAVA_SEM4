package trees;

public class AncestorsOfTree {
    static class Node{
        int data;
        Node left,right;

        Node(int data){
            this.data=data;
        }
    }
    static boolean ancestors(Node root, int target){
      if(root==null) return false;
      if(root.data==target)return true;
      if(ancestors(root.left, target)|| ancestors(root.right, target)){
          System.out.print(root.data+" ");
          return true;
      }
      return false;

    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(3);
        root.right = new Node(-2);

        root.left.left = new Node(5);
        root.left.right = new Node(0);

        root.right.right = new Node(2);
        ancestors(root,3);
    }
}
