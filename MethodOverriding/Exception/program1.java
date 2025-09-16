package MethodOverriding.Exception;

import java.io.FileNotFoundException;

class A {
   public  void display(){
       System.out.println("parent class");
   }
}
class B extends A{
    public void display() throws IndexOutOfBoundsException //FileNotFoundException
     {
        System.out.println("Child class");
    }
}
public class program1{
    public static void main(String[] args) {
        B b=new B();
        b.display();
    }
}
/*
RULE NO 1 :1.
If an overridden method does not throw an exception using throws clause, then
The overriding method can not throw any checked or compile-time exception.
The overriding method can throw any unchecked or runtime exception


In method overriding:
A subclass can declare the same, fewer, or narrower checked exceptions.
A subclass cannot introduce new checked exceptions that aren't in the superclass method.
IndexOutOfBoundException is an unchecked exception (subclass of RuntimeException).
In method overriding, Java allows the subclass method to throw:
Same exception
Fewer exceptions,
Subclass exceptions,
Or any unchecked exception (like RuntimeException, NullPointerException, ArithmeticException, etc.) – even if the parent method throws none
*/