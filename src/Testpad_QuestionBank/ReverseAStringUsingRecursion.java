package Testpad_QuestionBank;

public class ReverseAStringUsingRecursion {
    public static String revString(String str){
        if(str.length()==0){
            return "";
        }
        return revString(str.substring(1))+ str.charAt(0);
    }
    public static void main(String[] args) {
        String str= "Code";
        System.out.println(revString(str));
    }
}
