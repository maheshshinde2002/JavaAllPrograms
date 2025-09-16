package Inheritance.SingleLevel;
//Single level inheritance

class Animal1 {
    String sound;

    Animal1(String sound) {
        this.sound = sound;
    }

    void makeSound() {
        System.out.println("Animal makes a sound: " + sound);
    }
}

class Dog1 extends Animal1 {
    String breed;

    Dog1(String sound, String breed) {
        super(sound); // Invoking superclass constructor
        this.breed = breed;
    }

    void displayInfo() {
        System.out.println("Dog breed: " + breed);
    }
}

 public class Program4 {
    public static void main(String[] args) {
        Dog1 myDog = new Dog1("Woof", "Labrador");
        myDog.makeSound(); // Inherited from Animal
        myDog.displayInfo();
    }
}
