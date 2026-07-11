package PracticeQuestions;

public class LongestDistinvtCHarcterinString {
    public static int distinctK(String s,int k){
        int n=s.length();
        int max=-1;
        for(int i=0; i<n; i++){
            int[] freq= new int[256];
            int unique=0;
            for(int j=i; j<n; j++){
                char ch= s.charAt(j);
                if(freq[ch]==0){
                    unique++;
                }
                freq[ch]++;
                if(unique==k){
                    max=Math.max(max, j-i+1);
                }
                if(unique>k)break;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.println(distinctK("aaabbbccc",2));
    }
}
