package Stack;
import java.util.*;
public class POSTFIX {
    public static int evalPostfix(String str){
        Stack<Integer> st= new Stack<>();
        for(int i=0; i<str.length(); i++){
            char ch= str.charAt(i);
            if(ch >= '0' && ch <= '9'){
                st.push(ch-'0');
            }
            else{
                int b= st.pop();
                int a= st.pop();
                switch(ch){
                    case '+' : st.push(a + b); break;
                    case '-': st.push(a - b); break;
                    case '*': st.push(a * b); break;
                    case '/': st.push(a / b); break;
                }
            }
        }
        return st.pop();
    }

    public static void main(String[] args) {
        String s= "23*54*+9-";
        System.out.println(evalPostfix(s));
    }
}
