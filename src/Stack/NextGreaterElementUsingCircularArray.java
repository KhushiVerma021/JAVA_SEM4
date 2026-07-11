package Stack;
import java.util.*;
public class NextGreaterElementUsingCircularArray {
    public static void nextGreater(int[] arr){
        int n= arr.length;
        int[] res= new int[n];
        Stack<Integer> st= new Stack<>();
        for(int i=2*n-1; i>=0; i--){
            while(!st.isEmpty() && arr[st.peek()]<= arr[i%n]){
                st.pop();
            }
            if(i<n && !st.isEmpty()){
                res[i]= arr[st.peek()];
            }
            st.push(i%n);
        }
        for(int x: res){
            System.out.print(x+" ");
        }
    }

    public static void main(String[] args) {
        int[] arr = {29,4, 5, 2, 25};
       nextGreater(arr);
    }

}
