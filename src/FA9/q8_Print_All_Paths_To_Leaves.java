package FA9;
import java.sql.SQLOutput;
import java.util.*;
public class q8_Print_All_Paths_To_Leaves {
    static class Node {

        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static int totalPaths = 0;
    static void solve(Node root, int[] arr, int idx){
        if(root==null) return;
        arr[idx]= root.data;
        if (root.left == null && root.right == null) {
            for(int i=0; i<=idx; i++){
                System.out.print(arr[i]+" ");
            }
            System.out.println(idx);
            totalPaths++;
            return;



        }
        solve(root.left, arr, idx+1);
        solve(root.right,arr, idx+1);
    }

    // Print all root to leaf paths
    static void printPaths(Node root) {
        if(root==null) return;
        int[] arr= new int[1000];
        solve(root, arr, 0);
        System.out.println(totalPaths);

    }

    // Build Tree
    static Node buildTree(int[] arr, int n) {

        if (n == 0)
            return null;

        Node root = new Node(arr[0]);

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        int i = 1;

        while (!q.isEmpty() && i < n) {

            Node curr = q.poll();

            if (i < n && arr[i] != -1) {
                curr.left = new Node(arr[i]);
                q.add(curr.left);
            }

            i++;

            if (i < n && arr[i] != -1) {
                curr.right = new Node(arr[i]);
                q.add(curr.right);
            }

            i++;
        }

        return root;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Node root = buildTree(arr, n);



        printPaths(root);



        sc.close();
    }
}
