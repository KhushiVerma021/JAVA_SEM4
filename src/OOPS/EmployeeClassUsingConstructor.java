package OOPS;

public class EmployeeClassUsingConstructor {
    public static class Employee{
        int id;
        String name;
        double salary;
        Employee(int id, String name, double salary){
            this.id= id;
            this.name= name;
            this. salary= salary;
        }
        void display(){
            System.out.println("id= "+id+" name= "+name+" salary= "+salary);
        }
    }

    public static void main(String[] args) {
        Employee e1= new Employee(1,"Ram", 100000.0);
        e1.display();
    }
}
