package Stack;
import java.util.*;
public class StockSpan {
    public static int[] calSpan(int[] arr){
       int n= arr.length;
       int[] span= new int[n];
       Stack<Integer> st= new Stack<>();  //stack mai index store honge
       for(int i=0; i<n; i++){
           while(!st.isEmpty() && arr[st.peek()]<= arr[i]){
               st.pop();  //chote el htao
           }
           if(st.isEmpty()){
               span[i]= i+1;
           }
           else{
               span[i]= i- st.peek();
           }
           st.push(i);
       }
       return span;




    }

    public static void main(String[] args) {
        int[] price = {100, 80, 60, 70, 60, 75, 85};

        int[] result = calSpan(price);

        for (int x : result) {
            System.out.print(x + " ");
        }
    }
}
