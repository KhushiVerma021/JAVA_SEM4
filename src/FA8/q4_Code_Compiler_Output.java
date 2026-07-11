package FA8;
import java.util.*;
public class q4_Code_Compiler_Output {
    static boolean isBalanced(String str) {
        int n= str.length();
        Stack<Character> st= new Stack<>();
        for(int i=0; i<n ; i++){
            char ch= str.charAt(i);
            if(ch=='(' || ch=='{' || ch=='['){
                st.push(ch);
            }
            else if(ch=='}' || ch==')' || ch==']'){
                if(st.isEmpty()) return false;
                char top= st.pop();
                if((ch=='}' && top!='{' )|| (ch==')' && top!='(') || (ch==']' && top!='[')){
                    return false;
                }
            }

        }
        return st.isEmpty();
    }

    public static void main(String[] args) {

        // PDF Sample Input:
        // if(arr(4) > 9) { foo(arr[2]); }

        String str = "if(arr(4) > 9) { foo(arr[2]); }";

        boolean ans = isBalanced(str);

        if (ans) {

            System.out.println("Success");
        }
        else {

            System.out.println("Error");
        }
    }
}
