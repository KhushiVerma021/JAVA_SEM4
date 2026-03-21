package OOPS;

public class MethodsInJava {
    int sum(int x, int y){
        return x+y;
    }
    public static void main(String[] args) {
        int a= 10;
        int b= 20;

        //when you use the static keyword: don't need to create an obj
//        int c= sum(a,b);
//        System.out.println(c);


        //when you don't use the static keyword: create an object
        MethodsInJava obj= new MethodsInJava();
        int c= obj.sum(a,b);
        System.out.println(c);
    }
}
