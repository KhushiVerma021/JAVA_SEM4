package Testpad_QuestionBank;

public class PrintAllStringOfnBits {
    public static void print(int n, String ans){
        if(ans.length()==n){
            System.out.println(ans);
            return;
        }
        print(n, ans+'0');
        print(n, ans+'1');
    }

    public static void main(String[] args) {
        int n=3;
        print(n,"");

    }
}
