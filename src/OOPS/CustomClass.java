package OOPS;

class Employee{
    int id;
    String name;
    int salary;
    public void printDetails(){
        System.out.println(name+" "+id);
    }
    public int getSalary(){
        return salary;
    }
    public String getName(){
        return name;
    }
    public void setName(String n){
        name= n;
    }

}
public class CustomClass {
    public static void main(String[] args) {
        Employee e1= new Employee();  //Intantiating a new Employee object
        e1.id= 1;
        e1.name="Khushi";
        System.out.println(e1.id);
        System.out.println(e1.name);
        e1.printDetails();
        e1.salary= 50000;
        System.out.println(e1.getSalary());

        e1.setName("Khushi Verma");
        System.out.println(e1.getName());
    }
}
