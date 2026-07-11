package Stack;
import java.util.*;
public class InfixToPostfix {
    static int prec(char ch){
        if(ch=='+' || ch=='-')return 1;
        if(ch=='*' || ch=='/')return 2;
        if(ch=='^')return 3;
        return -1;

    }
    static String infixtopostfix(String s){
        Stack<Character>st= new Stack<>();
        String ans="";
        for(int i=0; i<s.length(); i++){
            char ch= s.charAt(i);
            //digit ya number directly ans mai daal do
            if(Character.isLetterOrDigit(ch)){
               ans+=ch;
            }
            //opening bracket stack mai daal do
            else if(ch=='('){
                st.push(ch);
            }
            //closing bracket
            else if (ch==')'){
                //jab tak opening bracket na mile opertor ans mai daal do
                while(st.peek()!='('){
                    ans+=st.pop();
                }
                // milne ke baad opening bracket hta do
                st.pop();
            }
            //operators
            else{
                // agar stack ka operator
                // zyada strong hai
                // ya equal hai
                // to pehle use answer me bhejo
                while(!st.isEmpty() && st.peek()!='(' && prec(st.peek())>=prec(ch)){
                    ans+=st.pop();
                }
                //current operator push krdo
                st.push(ch);
            }
        }
        while(!st.isEmpty()){
            ans+=st.pop();
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(infixtopostfix("A*(B+C)/D"));
    }
}
