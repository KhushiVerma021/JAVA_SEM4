package FA8;
import java.util.*;
public class q5_Reverse_Element_At_Prime_position_In_A_Queue {
    static boolean isPrime(int n) {
        if(n<2){
            return false;
        }
        for(int i=2; i*i<=n; i++){
            if(n%i==0){
                return false;
            }
        }
        return true;

    }

    // Function to reverse elements at prime positions
    static void changeQueueElements(Queue<Integer>q) {
        Stack<Integer> st= new Stack<>();
        int n= q.size();
        for(int i=0; i<n; i++){
            int x= q.remove();
            if(isPrime(i)){
                st.push(x);
            }
            q.add(x);
        }

        for(int i=0; i<n; i++){
            int val= q.remove();
            if(isPrime(i)){
                q.add(st.pop());
            }
            else{
                q.add(val);
            }
        }

    }

    // Function to print queue
    static void printQueue(int[] arr, int n) {

        for (int i = 0; i < n; i++) {

            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {

        // PDF Sample Input:
        // 8
        // 5 7 6 2 9 18 11 15

        int n = 8;

        int[] arr = {5, 7, 6, 2, 9, 18, 11, 15};

        Queue<Integer> q = new LinkedList<>();

        for (int x : arr) {
            q.add(x);
        }

        changeQueueElements(q);

        while (!q.isEmpty()) {
            System.out.print(q.remove() + " ");
        }
    }
}
