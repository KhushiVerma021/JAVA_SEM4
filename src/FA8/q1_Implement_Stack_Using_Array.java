package FA8;
import java.util.*;
public class q1_Implement_Stack_Using_Array {
    static class StackArray {

        int[] arr;
        int top;

        StackArray(int size) {
            arr= new int[size];
            top=-1;
        }

        // Push Operation
        void push(int data) {
            if(top==arr.length-1) {
                System.out.println("Stack Overflow");
                return;
            }
            arr[++top]= data;

        }

        // Pop Operation
        int pop() {
            if(top==-1){
                return -1;
            }
            int val= arr[top];
            top--;
            return val;

        }
    }

    public static void main(String[] args) {

        // PDF Sample Input:
        // 8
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

        StackArray st = new StackArray(q);

        int i = 0;

        while (i < queries.length) {

            int type = queries[i++];

            // Push
            if (type == 1) {

                int item = queries[i++];

                st.push(item);
            }

            // Pop
            else if (type == 2) {

                System.out.print(st.pop() + " ");
            }
        }
    }
}
