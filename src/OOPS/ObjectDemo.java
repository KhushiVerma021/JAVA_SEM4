package OOPS;
//toString(), equals(),
public class ObjectDemo {
//
//        public static void main(String[] args) {
//            ObjectDemo s1= new ObjectDemo();
//            System.out.println(s1);
//            Object obj= new Object();
//
//
//
//        }
    public static class Student{
        int roll;
        String name;
        Student(int r, String n){
            roll=r;
            name= n;
        }
        public String toString(){
            return roll+" "+name;
        }
}
//    class Child extends Student {
        public static void main(String[] args) {
            Student s1 = new Student(101, "Khushi");
            Student s2 = new Student(101, "Khushi");
            System.out.println(s1);
            System.out.println(s2);
            System.out.println(s1==s2);
            System.out.println(s2.equals(s1));

            String a= new String("Khushi");
            String b= new String("Khushi");

            System.out.println(a==b);
            System.out.println(a.equals(b));
            System.out.println(a.hashCode());
            System.out.println(b.hashCode());

        }
}

//}
