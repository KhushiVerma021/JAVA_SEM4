package Stack;
import java.util.*;
public class NextSmallerELementRightSIde {
    public static void nextSmaller(int [] arr){
        Stack<Integer> st= new Stack<>();
        int n= arr.length;
        int [] res= new int[n];
        for(int i=n-1; i>=0; i--) {
            while (!st.isEmpty() && st.peek()>= arr[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                res[i] = -1;
            }
            else {
                    res[i]= st.peek();
                }
            st.push(arr[i]);


        }
        System.out.println(Arrays.toString(res));

    }

    public static void main(String[] args) {
        int [] arr= {1,5,2,7,9};
        nextSmaller(arr);
    }
}
