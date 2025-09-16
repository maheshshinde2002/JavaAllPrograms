package Inheritance.SingleLevel;
// Single level Inheritance

class A {
    void display() {
        System.out.println("I am a method from class A");
    }
}

class B extends A {
     void print() {
        System.out.println("I am a method from class B");
    }
}
public class Program1 {
    public static void main(String[] args) {
        B objB = new B();
        objB.display();
        objB.print();
    }
}
