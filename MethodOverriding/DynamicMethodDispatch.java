package MethodOverriding;
 class X
{
    void m1()
    {
        System.out.println("m1-X");
    }
}
 class Y extends X
{
    // Overriding m1() method of superclass in the subclass.
    void m1()
    {
        System.out.println("m1-Y");
    }
}
 class Z extends Y
{
    // Overriding m1() method of superclass into the subclass.
    void m1()
    {
        System.out.println("m1-Z");
    }
}
public class DynamicMethodDispatch {
    public static void main(String[] args) {
        // Creating an object of class A.
        // Here, "a" is a reference variable of type A, which is pointing to the object of class A.
        X x = new X(); // Object of type A.
        x.m1();

        // Creating an object of class B.
        // Here, "b" is a reference variable of type B which is pointing to the object of class B.
        Y y = new Y();
        y.m1();

        // Creating an object of class C.
        // Here, "c" is a reference variable of type C, which is pointing to the object of class C.
        Z z = new Z(); // Object of type C.
        z.m1();

        X x2; // A reference variable of type A.
        x2 = y; // Reference a1 refers to Class B's object.
        x2.m1();

        x2 = z; // Reference a1 refers to Class C's object.
        x2.m1();

        Y b2 = z; // Reference variable b2 of type B refers to class C's object.
        b2.m1();
    }
}
