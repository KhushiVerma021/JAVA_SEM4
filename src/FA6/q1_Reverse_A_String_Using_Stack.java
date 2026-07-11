package FA6;
import java.util.*;

public class q1_Reverse_A_String_Using_Stack {
    static String reverseString(String str){
        Stack<Character> st= new Stack<>();
        String ans="";
        if(str.length()==0) return "";
        for(int i=0; i<str.length(); i++){
            char ch= str.charAt(i);
            st.push(ch);
        }
        while(!st.isEmpty()){
            ans+=st.pop();
        }
        return ans;
    }

    public static void main(String[] args) {

        // PDF Sample Input:
        // CodeQuotient
        // Code

        String str1 = "CodeQuotient";

        String str2 = "Code";

        System.out.println(reverseString(str1));

        System.out.println(reverseString(str2));
    }
}
