package Stack;
import java.util.*;
public class SlidingWindow {
    public static void slidingwindow(int[] arr, int k){
        Deque<Integer> dq= new ArrayDeque<>();
        int n= arr.length;
        for(int i=0; i<n; i++){
            if(!dq.isEmpty() && dq.peekFirst() == i-k){
                dq.removeFirst();
            }
            while(!dq.isEmpty() && arr[dq.peekLast()]<= arr[i]){
                dq.removeLast();
            }
            dq.addLast(i);
            if(i>=k-1){
                System.out.print(arr[dq.peekFirst()]+" ");
            }
        }
    }
    public static void main(String[] args) {
        int[] arr= {1,3,-1,-3,5,3,6,7};
        slidingwindow(arr,3);


    }
}
