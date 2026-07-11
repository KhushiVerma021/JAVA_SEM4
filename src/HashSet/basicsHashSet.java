package HashSet;
import java.util.*;
public class basicsHashSet {
    public static void main(String[] args) {
        HashSet<Integer> set= new HashSet<>();
        set.add(2);
        set.add(1);set.add(4);set.add(2);set.add(6);set.add(9);
        System.out.println(set.size());
        set.remove(6);
        System.out.println(set.size());


    }
    //HashSet unordered h , no duplicate element
}
