package PracticeQuestions;

public class LargetSubarrayWithSum0 {
    public static int subarray(int[] arr){
        int n= arr.length;
        int max=0;
        for(int i=0; i<n; i++){
            int sum=0;
            for(int j=i;j<n; j++){
                sum+=arr[j];
                if(sum==0){
                    max=Math.max(max,j-i+1);
                }
            }
        }
        if(max==0)return -1;
        return max;

    }

    public static void main(String[] args) {
        int [] arr= {11,2,-2,10,1,-4,-7,19};
        System.out.println(subarray(arr));
    }
}
