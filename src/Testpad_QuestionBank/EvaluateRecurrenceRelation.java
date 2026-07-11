package Testpad_QuestionBank;

public class EvaluateRecurrenceRelation {
    static int T(int n){
        if(n==0) return 1;
        return T(n-1)+2*n;
    }

    public static void main(String[] args) {
        int n=4;
        System.out.println(T(n));
    }

}
