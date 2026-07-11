package Testpad_QuestionBank;

public class ReverseFibonacciInRecursion {
    static int fib(int n){
        if(n==0 || n==1){
            return n;
        }
        return fib(n-1)+fib(n-2);
    }
    public static void fibonacci(int n){
        for(int i=n-1; i>=0; i--){
            System.out.println(fib(i)+" ");
        }
    }
    public static void main(String[] args) {
        int n=5;
        fibonacci(5);
    }
}
