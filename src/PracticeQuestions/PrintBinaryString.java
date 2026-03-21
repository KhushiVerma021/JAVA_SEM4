package PracticeQuestions;

public class PrintBinaryString {
    public static void print(int n, String result){
        if(n==0){
            System.out.println(result);
            return;
        }
        print(n-1, result+"0");
        print(n-1, result+"1");
    }
    public static void main(String[] args) {
        int n=2;
        print(2,"");
    }
}
