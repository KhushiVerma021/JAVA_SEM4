package FA8;
import java.util.*;
public class q3_Minimum_Bracket_Reversal {
    static int minimumReversals(String str) {
        int n= str.length();
        if(n%2!=0){
           return -1;
        }
        Stack<Character> st= new Stack<>();
        for(int i=0; i<n; i++){
            char ch= str.charAt(i);
            if(ch=='['){
                st.push(ch);
            }
            else{
                if(!st.isEmpty() && st.peek()=='['){
                    st.pop();
                }
                else{
                    st.push(ch);
                }

            }

        }
        int open=0, close=0;
        while(!st.isEmpty()){
            char ch = st.pop();
            if(ch=='[')open++;
            else close++;
        }
        return (open+1)/2+(close+1)/2;

    }

    public static void main(String[] args) {

        // PDF Sample Input:
        // ][

        String str = "][";

        int ans = minimumReversals(str);

        System.out.println(ans);

        String str2 = "[]";

        int ans2 = minimumReversals(str2);

        System.out.println(ans2);
    }
}
