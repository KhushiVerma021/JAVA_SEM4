package trees;

public class basicTrees {
    static class Node{
        char data;
        Node left, right;
        Node(char data){
            this.data=data;
        }
    }
    //DFS - pehle puri depth mai jao
    //Preorder: Root-> left -> right\
    static void preOrder(Node root){
        if(root== null) return;
        System.out.print(root.data+ " ");
        preOrder(root.left);
        preOrder(root.right);

    }

    //Inorder: Left ->  Root -> Right
    static void inOrder(Node root){
        if(root== null) return ;
        inOrder(root.left);
        System.out.print(root.data+ " ");
        inOrder(root.right);
    }

    //postOrder
    static void postOrder(Node root){
        if(root==null) return;
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data+" ");
    }

    public static void main(String[] args) {

        Node root = new Node('A');
        root.left = new Node('B');
        root.right = new Node('C');

        root.left.left = new Node('D');
        root.left.right = new Node('E');

        root.right.right = new Node('F');

       //preOrder
        System.out.print("Preorder Traversal: ");
        preOrder(root);
        System.out.println();
        //inOrder
        System.out.print("Inorder Traversal: ");
        inOrder(root);
        System.out.println();
        //postOrder
        System.out.print("Postorder Traversal: ");
        postOrder(root);
        System.out.println();
    }
}
