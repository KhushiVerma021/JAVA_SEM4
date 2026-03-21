package PracticeQuestions;

public class ProductOfDigit {
    public static int prod(int n){
        if(n==0) return 1;
        return (n%10)* prod(n/10);
    }
    public static void main(String[] args) {
        int n=234;
        System.out.println(prod(n));
    }
}
