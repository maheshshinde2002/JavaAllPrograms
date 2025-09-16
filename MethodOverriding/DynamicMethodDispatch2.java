package MethodOverriding;

 class R
{
    R()
    {
        System.out.println("Parent class constructor");
        m1();
    }
    void m1()
    {
        System.out.println("Parent method");
    }
}
 class S extends R
{
    S()
    {
        System.out.println("Child class constructor");
    }
    void m1()
    {
        System.out.println("Child class method");
    }
}
public class DynamicMethodDispatch2 extends S {
    public static void main(String[] args)
    {
        S s = new S();
        s.m1();
        System.out.println("----------------------------");

        R r = new S();
        r.m1();
        System.out.println("----------------------------");

        S s2 = new DynamicMethodDispatch2();
        s2.m1();
    }
}
/*💡 Key Concepts:
Constructors run top-down: Parent constructor → Child constructor.
If a method is overridden, the version in the actual object is called—even inside constructors (this is called dynamic method dispatch).
This can cause surprising behavior if the base class constructor calls a method that is overridden in the child class.

✅ 1. S s = new S();
Calls S() → which automatically calls super() (i.e., R()):
R():
prints: Parent class constructor
calls m1() → overridden → so S’s m1() is called:
prints: Child class method
back to S():
prints: Child class constructor
After constructor: s.m1(); → again calls overridden S’s m1(
prints: Child class method

✅ 2. R r = new S();
A R-type reference to an S object.
Constructor call:
R() → prints: Parent class constructor
calls m1() → overridden → S’s m1():
prints: Child class method
then S();
prints: Child class constructor
After construction: r.m1();
reference is type R, but object is S → so S’s m1() is called
prints: Child class method

✅ 3. S s2 = new DynamicMethodDispatch2();
DynamicMethodDispatch2() constructor (not explicitly defined) → inherits from S()
Constructor flow:
R():
prints: Parent class constructor
calls m1() → overridden → S’s m1():
prints: Child class method
then S():
prints: Child class constructor
After construction: s2.m1(); → object is DynamicMethodDispatch2, but no override → so S’s m1() is calle
prints: Child class method
 */