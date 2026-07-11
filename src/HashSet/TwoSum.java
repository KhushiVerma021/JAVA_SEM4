package HashSet;
import java.util.*;
public class TwoSum {
    static boolean twoSum(int[] arr, int t){
        HashSet <Integer> set= new HashSet<>();
        for(int el: arr){
            int rem= t-el;
            if(set.contains(rem)){
                return true;
            }
            set.add(el);
        }
        return false;
    }
    public static void main(String[] args) {
        int[] arr= {0,-1,2,-3,1};
        int t=-2;
        System.out.println(twoSum(arr,t));
    }
}
