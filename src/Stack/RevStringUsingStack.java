package Stack;
import java.util.*;
public class RevStringUsingStack {

    public static void main(String[] args) {
        String str= "Hello World";
        Stack<Character> st= new Stack<>();
        for(int i=0; i<str.length(); i++){
            char ch= str.charAt(i);
            st.push(ch);
        }
        StringBuilder rev= new StringBuilder();
        while(!st.isEmpty()){
            rev.append(st.pop());
        }
        System.out.println(rev.toString());
    }
}
