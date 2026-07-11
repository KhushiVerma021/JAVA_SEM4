package Testpad_QuestionBank;

public class ActorAndActressUsingInheritance {
    static class Person
    {

        protected String name;
        protected String color;
        protected int number_of_eyes;
        protected int debut_year;
        Person(String name,String color,int number_of_eyes,int debut_year){
            this.name= name;
            this.color=color;
            this.number_of_eyes=number_of_eyes;
            this.debut_year=debut_year;
        }
    }
    static class Actor extends Person {
        Actor(String name, String color, int number_of_eyes, int debut_year){
            super(name,color,number_of_eyes,debut_year);
        }
        @Override
        public  String toString(){
            return "The person "+name+" is an Actor. He is "+color+" in color, has "+number_of_eyes+" eyes and debut in "+debut_year;
        }

    }
    static class Actress extends Person
    {
        Actress(String name, String color, int number_of_eyes, int debut_year){
            super(name,color,number_of_eyes,debut_year);
        }
        @Override
        public  String toString(){
            return "The person "+name+" is an Actress. She is "+color+" in color, has "+number_of_eyes+" eyes and debut in "+debut_year;
        }
    }

    public static void main(String[] args) {
        Actor actor = new Actor("Amitabh", "BROWN", 2, 1965);
        Actress actress = new Actress("Hema", "White", 2, 1975);

        System.out.println(actor);
        System.out.println(actress);
    }

}
