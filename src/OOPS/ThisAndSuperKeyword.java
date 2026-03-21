package OOPS;
class EkClass{
    int a;
    EkClass(int a){
        this.a=a;
    }
    public int returnOne(){
        return 1;
    }

    public int getA() {
        return a;
    }

    public void setA(int a) {
        this.a = a;
    }
}
class DoClass extends EkClass{
    DoClass(int c){
        super(c); //used to refer immediate parent class object and to invoke parent class constructor
        System.out.println("Mai ek constructor hun");
    }
}
public class ThisAndSuperKeyword {
    public static void main(String[] args) {
        EkClass e= new EkClass(65);
        DoClass d= new DoClass(5);
        System.out.println(e.getA());
        System.out.println(d.getA());
    }
}
