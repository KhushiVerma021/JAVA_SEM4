package Testpad_QuestionBank;

public class MergeStudentArray {
    public static int[] merge(int[] arr1, int[] arr2){
        int m= arr1.length;
        int n= arr2.length;
        int[] res= new int[m+n];
        int i=0,j=0,k=0;
        while(i<m && j<n){
            if(arr1[i]>= arr2[j]){
                res[k++]= arr1[i++];
            }
            else{
                res[k++]= arr2[j++];
            }
        }
        while(i<m){
            res[k++]= arr1[i++];
        }
        while(j<n){
            res[k++]= arr2[j++];
        }
        return res;


    }
    public static void main(String[] args) {
        int[] marks1 = {6, 3, 2, 1};
        int[] marks2 = {7, 5, 4};

        int[] result = merge(marks1, marks2);

        for (int x : result) {
            System.out.print(x + " ");
        }
    }
}
