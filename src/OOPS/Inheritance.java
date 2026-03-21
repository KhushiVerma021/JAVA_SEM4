package OOPS;
class Base{
    int x;
    Base(){
        System.out.println("I am Base Constructor");
    }
    public int getX(){
        return x;
    }
    public void setX(int x){
        this.x=x;
    }
    public void printMe(){
        System.out.println(x);
    }

}
class Derived extends Base{
    int y;
    Derived(){
        System.out.println("I am Derived Constructor");
    }
    public int getY(){
        return y;
    }
    public void setY(int y){
        this.y=y;
    }
    public void printMe(){
        System.out.println(y);
    }
}
public class Inheritance {
    public static void main(String[] args) {
        //Base class obj
        Base b= new Base();
        b.setX(4);
        System.out.println(b.getX());

        //Derived class obj
        Derived d= new Derived();
        d.setX(6);
        System.out.println(d.getX());
    }
}
