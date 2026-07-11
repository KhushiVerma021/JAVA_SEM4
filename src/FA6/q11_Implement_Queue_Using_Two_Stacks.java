package FA6;
import java.util.*;
public class q11_Implement_Queue_Using_Two_Stacks {
    static class QueueUsingStacks {

        Stack<Integer> s1 = new Stack<>();

        Stack<Integer> s2 = new Stack<>();

        // Enqueue Operation
        void enqueue(int data) {

            s1.push(data);
        }

        // Dequeue Operation
        int dequeue() {

          if(s1.isEmpty() && s2.isEmpty()){
              return -1;
          }
          if(s2.isEmpty()) {
              while (!s1.isEmpty()) {
                  s2.push(s1.pop());
              }
          }
          return s2.pop();
        }
    }

    public static void main(String[] args) {

        // PDF Sample Input:
        // 1 3 2 1 4 1 2 2 1 6 2 2

        int q = 8;

        int[] queries = {
                1, 3,
                2,
                1, 4,
                1, 2,
                2,
                1, 6,
                2,
                2
        };

        QueueUsingStacks q1 = new QueueUsingStacks();

        int i = 0;

        while (i < queries.length) {

            int type = queries[i++];

            // Enqueue
            if (type == 1) {

                int item = queries[i++];

                q1.enqueue(item);
            }

            // Dequeue
            else if (type == 2) {

                System.out.print(q1.dequeue() + " ");
            }
        }
    }

}
