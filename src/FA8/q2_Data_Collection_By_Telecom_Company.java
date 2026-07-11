package FA8;
import java.util.*;
public class q2_Data_Collection_By_Telecom_Company {
    static int collectData(int[] height, int n) {
        int sum=0;
        Stack<Integer> st= new Stack<>();
        int[] res= new int[n];
        for(int i=n-1; i>=0; i--){
            while(!st.isEmpty() && st.peek()<= height[i]){
                st.pop();
            }
            if(st.isEmpty()){
                res[i]=-1;
            }
            else{
                res[i]= st.peek();
            }
            st.push(height[i]);
        }
        for(int i: res){
            sum+=i;
        }
        return sum;


    }

    public static void main(String[] args) {

        // PDF Sample Input:
        // 4
        // 1 2 3 4

        int n = 4;

        int[] height = {1, 2, 3, 4};

        int ans = collectData(height, n);

        System.out.println(ans);
    }
}
