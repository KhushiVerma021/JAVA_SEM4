package queue;
import java.util.*;
public class PalindromeUsingDeque {
    public static boolean isPalindrome(String str){
        Deque<Character> dq= new ArrayDeque<>();
        for(int i=0; i<str.length(); i++){
            char ch= str.charAt(i);
            //String ke har character ko deque me daalo

            dq.addLast(ch);
        }

        //Jab tak 1 se zyada elements hain

        while(dq.size()>1){

            // Front aur back characters nikalo

            char first= dq.removeFirst();
            char last= dq.removeLast();

            //Compare karo
             if(first!=last){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String str = "madam";

        if (isPalindrome(str)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}
