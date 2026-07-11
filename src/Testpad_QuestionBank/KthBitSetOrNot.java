package Testpad_QuestionBank;

public class KthBitSetOrNot {
    static int checkBit(int n,int k){
        if(k==0) return 0;
        if(k==1) return 1;
        return checkBit(n/2, k-1);
    }
    public static void main(String[] args) {
        System.out.println(checkBit(10, 2)); // 1
        System.out.println(checkBit(5, 5));  // 0
    }
}
