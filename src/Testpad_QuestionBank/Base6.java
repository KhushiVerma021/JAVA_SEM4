package Testpad_QuestionBank;
import java.util.*;
public class Base6 {
    static int base6DigitSum(int n){
        if(n==0) return 0;
        return (n%6)+ base6DigitSum(n/6);
    }
    static int countInversion(int[] arr){
        int n= arr.length;
        int count=0;
        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                if(arr[i]>arr[j])count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        sc.nextLine(); // consume newline

        String input = sc.nextLine();
        String[] parts = input.split(",");

        int[] C = new int[N];

        // Build C array
        for (int i = 0; i < N; i++) {
            int num = Integer.parseInt(parts[i].trim());
            C[i] = base6DigitSum(num);
        }

        // Count inversions
        int result = countInversion(C);

        System.out.println(result);
    }
}
