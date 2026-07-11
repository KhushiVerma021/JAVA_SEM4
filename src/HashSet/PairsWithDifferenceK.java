package HashSet;

import java.util.HashSet;

public class PairsWithDifferenceK {
    static int countpairs(int[] arr, int k){
        HashSet<Integer> set= new HashSet<>();
        int count=0;
        for(int el: arr){
            set.add(el);
        }
        for(int el: arr){
            int num= el+k;
            if(set.contains(num)){

                count++;
            }
        }
        return count;

    }

    public static void main(String[] args) {
        int[] arr= {1,4,1,4,5};
        int k=3;
        System.out.println(countpairs(arr,k));
    }
}
