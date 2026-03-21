package PracticeQuestions;

public class q4 {
    static class temp {
        int roll, marks;
        temp(int r, int m) {
            roll = r;
            marks = m;
        }
    }

    public static void merge(temp[] arr, int left, int mid, int right){
        temp[] t = new temp[right - left + 1];
        int i = left, j = mid + 1, k = 0;
        while(i <= mid && j <= right){
            if(arr[i].marks < arr[j].marks ||
                    (arr[i].marks == arr[j].marks && arr[i].roll < arr[j].roll)) {

                t[k++] = arr[i++];
            }
            else{
                t[k++] = arr[j++];
            }
        }

        while(i <= mid) t[k++] = arr[i++];
        while(j <= right) t[k++] = arr[j++];
        for(int x = 0; x < t.length; x++){
            arr[left + x] = t[x];   // FIXED
        }
    }

    public static void mergeSort(temp[] arr, int left, int right){  // FIXED
        if(left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }
    public static void main(String[] args) {
        temp[] arr = {
                new temp(101, 90),
                new temp(102, 80),
                new temp(103, 90)
        };
        mergeSort(arr, 0, arr.length - 1);
        for(temp s : arr){
            System.out.println(s.roll + " " + s.marks);
        }
    }
}