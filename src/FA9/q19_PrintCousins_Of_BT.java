package FA9;
import java.util.*;
public class q19_PrintCousins_Of_BT {
    static class Node {

        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    // Print cousins
    static int level=0;
    static int count=0;
    static void printCousins(Node root,int key){
        findlevel(root, key,0);
        print(root, key, 0);
        if(count==0){
            System.out.println("-1");
        }
    }
    static void findlevel(Node root, int key, int lvl){
        if(root==null) return;
        if(root.data==key){
            level=lvl;
            return;
        }
        findlevel(root.left, key, lvl+1);
        findlevel(root.right, key, lvl+1);

    }

    static void print(Node root, int key, int currlevel){
        if(root==null){
            return;
        }
        if(root.left!=null && root.left.data==key || root.right!=null && root.right.data==key){
            return;
        }
        if(level==currlevel && key!=root.data){
            System.out.print(root.data+" ");
            count++;
            return;

        }

        print(root.left, key, currlevel+1);
        print(root.right, key, currlevel+1);

    }

    public static void main(String[] args) {

        // PDF Example:
        // key = 6

        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        root.right.left = new Node(6);

        int key = 6;

        printCousins(root, key);
    }
}
