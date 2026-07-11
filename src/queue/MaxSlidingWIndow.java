package queue;
import java.util.*;
public class MaxSlidingWIndow {
    public static void maxSlidingWindow(int[] arr, int k) {
        if(arr.length==0 || k<=0){
            System.out.println("Invalid");
            return;
        }
        Deque<Integer> dq= new ArrayDeque<>();
        int n= arr.length;
        for(int i=0; i<n; i++){

            //window ke bahar wale index ko front se hatao:
            // agar index i-k ke equal h toh mtlb vo index window se bahar h or usko hta do
            if(!dq.isEmpty() && dq.peekFirst()==i-k){
                dq.removeFirst();
            }

            //chote elements ko back se htao:
            //agr curr el se chote h vo kabhi max ni bnege
            while(!dq.isEmpty() && arr[dq.peekLast()]< arr[i]){
                dq.removeLast();
            }


            //curr idx ko deque m add kro
            dq.addLast(i);

            //jab window complete ho jaye
            if(i>=k-1){

                // max humesha front pr hoga
                System.out.println(arr[dq.peekFirst()]+" ");
            }

        }


    }

    public static void main(String[] args) {
        int[] arr = {10,-3,2,40,20,30,10,5};
        int k = 3;

        maxSlidingWindow(arr, k);
    }
}