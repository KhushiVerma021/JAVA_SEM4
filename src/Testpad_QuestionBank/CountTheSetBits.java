package Testpad_QuestionBank;

public class CountTheSetBits {
    static int setBit(int n){
        int count=0;
        while(n>0){
            if((n&1)==1){
                count++;

            }
            n= n>>1;
        }
        return count;
    }
    public static void main(String[] args) {
        int n= 14;
        System.out.println(setBit(n));
    }
}
