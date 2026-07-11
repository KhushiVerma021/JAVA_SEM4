package Stack;
import java.util.*;
public class FirstNegativeNumberInWindow {
    public static void negnum(int[] arr, int k){
        Deque<Integer> dq= new ArrayDeque<>();
        int n= arr.length;
        for(int i=0; i<n; i++){
            if(!dq.isEmpty() && dq.peekFirst()==i-k){
                dq.removeFirst();
            }
            if(arr[i]<0){
               dq.addLast(i);
            }
            if(i>=k-1){
                if(dq.isEmpty()){
                    System.out.print("0 ");
                }
                else{
                    System.out.print(arr[dq.peekFirst()]+" ");
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] arr= {12,-1,-7,8,-15,30,16,28};
        negnum(arr,3);
    }
}
