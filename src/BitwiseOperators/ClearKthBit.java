package BitwiseOperators;

public class ClearKthBit {
    public static void main(String[] args) {
        int n=5;
        int k=2;
        int mask= 1<<k;
        int result= n& ~mask;
        System.out.println(result);
    }
}
