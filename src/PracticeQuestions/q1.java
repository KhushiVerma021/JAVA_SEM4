package PracticeQuestions;

public class q1 {
    public static int findMax(int[] arr, int st, int end) {
        if (st == end) {
            return arr[st];
        }
        int mid = st + (end - st) / 2;
        int leftMax = findMax(arr, st, mid);
        int rightMax = findMax(arr, mid + 1, end);
        return Math.max(leftMax, rightMax);
    }

    public static void main(String[] args) {
        int[] arr = {45, 60, 20, 90, 30, 80};
        int ans = findMax(arr, 0, arr.length - 1);
        System.out.println(ans);
    }
}