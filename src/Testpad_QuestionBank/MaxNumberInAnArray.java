package Testpad_QuestionBank;

public class MaxNumberInAnArray {
    static int num(int[]arr, int n){
        int total= n*(n+1)/2;
        int sum=0;
        for(int i=0; i<arr.length; i++){
            sum+=arr[i];
        }
        return total-sum;
    }

    public static void main(String[] args) {
        int [] arr= {1,5,4,6,2};
        System.out.println(num(arr,6));

        int [] arr2= {1, 2 ,4 ,6 ,3 ,7 ,8};
        System.out.println(num(arr2,8));

    }
}
