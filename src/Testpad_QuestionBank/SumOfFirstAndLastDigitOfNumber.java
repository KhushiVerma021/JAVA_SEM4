package Testpad_QuestionBank;

public class SumOfFirstAndLastDigitOfNumber {
    public static int first(int n){
        if(n<10)return n;
        return first(n/10);
    }
    public static int sumFirstLast(int n){
        int last= n%10;
        int first= first(n);
        return first+last;
    }

    public static void main(String[] args) {
        int n=12345;
        System.out.println(sumFirstLast(n));
    }
}
