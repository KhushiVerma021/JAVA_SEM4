package Testpad_QuestionBank;

public class SumOfAllDigitUsingRec {
    public static int sum(int n){
        if(n==0) return 0;
        return (n%10)+ sum(n/10);
    }

    public static void main(String[] args) {
        int a= sum(1729);
        System.out.println(a);
    }
}
