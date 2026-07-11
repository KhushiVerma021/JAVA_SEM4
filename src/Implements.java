import java.util.*;
public class Implements {
    // Parent class
    static class Animal {
        void eat() {
            System.out.println("Animal is eating");
        }
    }

    // Interface
    interface Pet {
        void play();
    }

    // Child class
    static class Dog extends Animal implements Pet {

        // Interface method implementation
        public void play() {
            System.out.println("Dog is playing");
        }

        void bark() {
            System.out.println("Dog is barking");
        }
    }

    // Main class
    public class Main {
        public static void main(String[] args) {
            Dog d = new Dog();

            d.eat();   // from Animal (extends)
            d.play();  // from Pet (implements)
            d.bark();  // own method
        }
    }



}
