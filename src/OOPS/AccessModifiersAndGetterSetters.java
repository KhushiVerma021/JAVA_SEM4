package OOPS;
class MyEmployee{
    private int id;
    private String name;
    public void setId(int ID){
        id= ID;
    }
    public void setName(String n){
        name=n;
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }

}
public class AccessModifiersAndGetterSetters {
    public static void main(String[] args) {
        MyEmployee e1= new MyEmployee();
//        e1.id=1;
//        e1.name="Khushi";   //Throws error due to private access modifiers
        e1.setId(1);
        e1.setName("Khushi");
        System.out.println("Employee id: "+e1.getId()+" and name: "+ e1.getName());
    }
}
