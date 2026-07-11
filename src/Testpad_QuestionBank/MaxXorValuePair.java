package Testpad_QuestionBank;

public class MaxXorValuePair {
    static int pair(int [] arr){
        int max= Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                int xor= arr[i]^ arr[j];
                if(xor>max){
                    max=xor;
                }
            }
        }
        return max;
    }

    public static void main(String[] args) {

    }
}
