package Stack;
import java.util.*;
public class RemoveConsecutiveSequence {
    public static int[] remove(int[] arr){
        int n= arr.length;
        Stack<Integer> st= new Stack<>();

        for(int i=0; i<n; i++){
            //stack empty hai ya current el different h
            if(st.size()==0 || st.peek() != arr[i]){
                st.push(arr[i]);  //stack mai push krdo
            }

            //current element same hai stack ke top se
            else if(arr[i]==st.peek()){

                //check kro ki ye last element hai ya next element different
                if(i==n-1 || arr[i] != arr[i+1]){

                    //kyuki pura duplicate sequence remove krna hai
                    st.pop();
                }
            }
        }
        int [] res= new int[st.size()];
        int m= res.length;
        for(int i= m-1; i>=0; i--){
            res[i]= st.pop();
        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr= {1,2,2,3,3,3,4};
        int[] res= remove(arr);
        for(int i=0; i<res.length; i++){
            System.out.print(res[i]+" ");
        }
    }
}
