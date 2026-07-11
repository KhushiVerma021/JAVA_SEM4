package HashSet;
import java.util.*;
//return the count of all distinct element in the arr
public class FindDistinctElement {
    public static int distinct(int[] arr){
        HashSet<Integer> set= new HashSet<>();
        for(int el: arr){
            set.add(el);
        }
        return set.size();
    }

    public static void main(String[] args) {
        int [] arr= {2,2,3,2};
        System.out.println(distinct(arr));
    }
}
