package Stack;
import java.util.*;
public class NextGreaterElementLeftSide {
    public static void nextGreater(int[] arr){
        Stack<Integer> st= new Stack<>();
        int n= arr.length;
        int[] res= new int[n];
        for(int i=0; i<arr.length; i++){
            while(!st.isEmpty() && st.peek()<= arr[i]){
                st.pop();
            }
            if(st.isEmpty()){
                res[i]=-1;
            }
            else{
                res[i]= st.peek();
            }
            st.push(arr[i]);
        }
        System.out.println(Arrays.toString(res));


    }

    public static void main(String[] args) {
        int[] arr= {4,5,2,10};
        nextGreater(arr);

    }
}
