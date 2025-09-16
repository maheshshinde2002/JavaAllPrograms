package Abstraction;

 abstract class AbstractClass
{
    int x = 10; // Data member.
    AbstractClass()
    {
        System.out.println("AbstractClass constructor");
    }
    final void m1()
    {
        System.out.println("Final method");
    }
    void m2()
    {
        System.out.println("Instance method");
    }
    static void m3()
    {
        System.out.println("Static method");
    }
    abstract void msg(); // abstract method declaration.
}
public class program1 extends AbstractClass
{
    program1()
    {
        System.out.println("AbsTest class constructor");
    }

    // Implementation of abstract method in the subclass.
    void msg()
    {
        System.out.println("Hello Java");
    }
    public static void main(String[] args)
    {
        program1 t = new program1();
        t.msg();
        t.m1();
        t.m2();
        m3();
        System.out.println("x = " +t.x);
    }
}
