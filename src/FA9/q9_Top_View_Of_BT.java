package FA9;
import javax.imageio.stream.IIOByteBuffer;
import java.util.*;
public class q9_Top_View_Of_BT {
    static class Node {

        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            left = right = null;
        }
    }

    // Pair class
    static class Pair {

        Node node;
        int col;

        Pair(Node node, int col) {
            this.node = node;
            this.col=col;
        }
    }

    // Function to print top view
    public static void printTopView(Node root) {
        if(root==null) return;
        Queue<Pair> q= new LinkedList<>();
        TreeMap<Integer,Integer> map= new TreeMap<>();
        q.add(new Pair(root,0));
        while(!q.isEmpty()){
            Pair p= q.poll();
            Node curr= p.node;
            int col= p.col;
            if(!map.containsKey(col)){
                map.put(col,curr.data);
            }
            if(curr.left!=null){
                q.add(new Pair(curr.left, col-1));
            }
            if(curr.right!=null){
                q.add(new Pair(curr.right, col+1));
            }


        }
        for(int val: map.values()){
            System.out.print(val+" ");
        }

    }

    // Build tree from level order
    public static Node buildTree(int[] arr, int n) {

        if (n == 0)
            return null;

        Node root = new Node(arr[0]);

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        int i = 1;

        while (!q.isEmpty() && i < n) {

            Node curr = q.poll();

            // Left child
            if (arr[i] != -1) {
                curr.left = new Node(arr[i]);
                q.add(curr.left);
            }

            i++;

            // Right child
            if (i < n && arr[i] != -1) {
                curr.right = new Node(arr[i]);
                q.add(curr.right);
            }

            i++;
        }

        return root;
    }

    // Main function
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Node root = buildTree(arr, n);

        printTopView(root);

        sc.close();
    }
}
