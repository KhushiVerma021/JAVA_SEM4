package Testpad_QuestionBank;

public class ImplementRecurrenceRelation {
    static int relation(int n){
        if(n==0) return 0;
        return  relation(n-1)+3*n;

    }

    public static void main(String[] args) {
        int n=5;
        System.out.println(relation(n));
    }
}
