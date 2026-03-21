package OOPS;

import java.awt.*;

public class RectangleClassUsingConstructor {
    public static class rectangle{
        int length;
        int breadth;
        rectangle(int l, int b){
            this.length=l;
            this.breadth=b;
        }
        int area(){
            return length*breadth;
        }
    }

    public static void main(String[] args) {
        rectangle r1= new rectangle(10,20);
        System.out.println(r1.area());
    }
}
