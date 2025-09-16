package Inheritance.SingleLevel;

// Single Level Inheritance

class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }
}

public class Program3 {
    public static void main(String[] args) {
        Dog D1 = new Dog();
        D1.eat(); // Inherited from Animal
        D1.bark();
    }
}
