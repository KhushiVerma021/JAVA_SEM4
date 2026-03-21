package OOPS;

public class MethodOverloading {
    static void foo(){
        System.out.println("HIIIIII");
    }
    static void foo(int a){       //a is a parameter which is in function
        System.out.println("HIIIIIII "+ a);
    }
    public static void main(String[] args) {
        int a= 10;

        //Method Overloading
        foo();
        foo(2000);    //2000 is argument which is actual
    }
}
