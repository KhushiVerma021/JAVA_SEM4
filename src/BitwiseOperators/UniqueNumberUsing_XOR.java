package BitwiseOperators;

public class UniqueNumberUsing_XOR {
    public static void main(String[] args) {
        int[] arr= {2,3,5,3,2};
        int ans=0;
        for(int x: arr){
            ans ^= x;
        }
        System.out.println(ans);
    }
}
