package HashSet;
import java.util.*;
public class FindMissingEl {
    public static List<Integer> findmissingelements(int[] arr){
        HashSet<Integer> set= new HashSet<>();
        ArrayList<Integer> ans= new ArrayList<>();
        int min= Integer.MAX_VALUE;
        int max= Integer.MIN_VALUE;
        for(int i: arr){
            set.add(i);
            min= Math.min(min,i);
            max= Math.max(max, i);

        }
        for(int i=min;i<=max; i++){
            if(!set.contains(i)){
                ans.add(i);
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] nums = {1,4,2,5,7};
        System.out.println(findmissingelements(nums));
    }
}
