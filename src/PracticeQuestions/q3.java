package PracticeQuestions;

public class q3 {
    public static int unique(int[] arr){
        int res=0;
        for(int i=0; i<32; i++){
            int sum=0;
            for(int x: arr){
                if(((x>>i)&1)==1){
                    sum++;
                }
            }
            if(sum%3!=0){
                res= res| (1<<i);
            }

        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr= {5,5,5,8,8,8,3};
        System.out.println(unique(arr));
    }
}
