package FA6;
import java.util.*;
public class q2_Reverse_A_Given_Queue {
    static void reverseQueue(Queue<Integer> q){
        Stack<Integer> st= new Stack<>();
        while(!q.isEmpty()){
            st.push(q.remove());
        }

        while(!st.isEmpty()){
            q.add(st.pop());
        }
    }

    // Function to print queue
    static void printQueue(Queue<Integer> q) {

        while (!q.isEmpty()) {

            System.out.print(q.remove() + " ");
        }
    }

    public static void main(String[] args) {

        // PDF Sample Input:
        // 1 2 3 4

        Queue<Integer> q = new LinkedList<>();

        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);

        reverseQueue(q);

        printQueue(q);
    }
}
