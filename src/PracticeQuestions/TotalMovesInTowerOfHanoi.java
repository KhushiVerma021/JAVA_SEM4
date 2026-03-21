package PracticeQuestions;

public class TotalMovesInTowerOfHanoi {
    public static int moves(int n){
        if(n==1)return 1;
        return 2*moves(n-1)+1;
    }

    public static void main(String[] args) {
        int n=3;
        System.out.println(moves(n));
    }
}
