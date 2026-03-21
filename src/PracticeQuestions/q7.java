package PracticeQuestions;
import java.util.*;
public class q7 {
    public static int countUnique(String[] emails) {
        HashSet<String> set = new HashSet<>();
        for(String e : emails) {
            set.add(e);
        }
        return set.size();
    }

    public static void main(String[] args) {
        String[] emails = {"a@gmail.com", "b@gmail.com", "a@gmail.com", "c@gmail.com", "b@gmail.com"};
        int ans = countUnique(emails);
        System.out.println(ans);
    }

}
