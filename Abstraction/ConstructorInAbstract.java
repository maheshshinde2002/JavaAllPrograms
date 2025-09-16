package Abstraction;
 abstract class Employee
{
    private String name;
    private int id;

    public Employee(String name, int id)
    {
        this.name = name;
        this.id = id;
    }
    // Declaration of concrete method.
    void m1()
    {
        System.out.println("Name: " +name);
        System.out.println("Id: " +id);
    }
}
public class ConstructorInAbstract extends Employee
{
    public ConstructorInAbstract(String name, int id)
    {
        super(name, id); // This statement is used to call super class constructor.
    }
    public static void main(String[] args)
    {
// Creating an object of the subclass of abstract class.
        ConstructorInAbstract e = new ConstructorInAbstract("Deep", 10202);
        e.m1();
    }
}

 /*
 Why abstract class has constructor even though we cannot create object?
We cannot create an object of abstract class but we can create an object of subclass of abstract class.
When we create an object of subclass of an abstract class, it calls the constructor of subclass.
This subclass constructor has super in the first line that calls constructor of an abstract class. Thus,
 the constructors of an abstract class are used from constructor of its subclass.
If the abstract class doesn’t have a constructor, a class that extends that abstract class will not get compiled
. Let’s understand this concept with the help of an example program in a better way.
 

 Now consider the above program. When we have created an object of subclass, it immediately calls Engineer class constructor.
 In the first line of constructor,
 super keyword calls the superclass constructor (Employee).
 Thus, the superclass constructor is executing when creating an object of subclass.
 By executing this superclass constructor, JVM is initializing to non-static variables name and id in the abstract class.
 Now suppose if an abstract class does not allow to define constructor, in such a case,
 is it possible to initialize the value of non-static variables in abstract class?
 Answer is no because, without object creation of abstract class, we cannot initialize non-static variables.
         Therefore,  an abstract class allows constructors to initialize variables.
 Let us take an example program in which an abstract class reference refers to the subclass objects.
 Abstract class reference can be used to call methods of the subclass.*/
