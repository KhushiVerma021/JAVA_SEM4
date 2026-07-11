package Testpad_QuestionBank;

public class BinaryEquivalentUsingRecursion {
    static int decimaltobinary(int n){
        if(n==0) return 0;
        return (n%2)+10*decimaltobinary(n/2);
    }
    public static void main(String[] args) {
        int a= decimaltobinary(19);
        System.out.println(a);
    }
}
