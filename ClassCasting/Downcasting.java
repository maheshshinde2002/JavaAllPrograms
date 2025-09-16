package ClassCasting;


     class D {
        void m1() {
            System.out.println("Superclass method");
        }
    }
     class M extends A{
        void m2(){
            System.out.println("Subclass method");
        }
    }
    public class Downcasting {
        public static void main(String[] args)
        {
            M b; // b is a subclass reference variable.
            b = (M)new A(); // specialization (narrowing) because b is referring to a superclass object.
            b.m1();
        }
    }

     /*As you observe in the above program, method call b.m1() is not executing the super class method.
     Similarly, if we call subclass method m2() as b.m2(); it will give the same error message.
             Hence, we cannot access any of the methods of the superclass or subclass in the specialization.
     We will get 0% functionality in this case.

     The solution to this problem is available. We will not create an object of superclass as we did in the previous case.
      This time, we will create a reference of superclass to refer to subclass object and will use narrowing (specialization) concept.
     */
    /*
     public class A {
         void m1() {
             System.out.println("Superclass method");
         }
     }
     public class B extends A{
         void m2() {
             System.out.println("Subclass method");
         }
     }
     public class CastingTest {
         public static void main(String[] args)
         {
             A a; // a is a superclass reference variable.
             a = new B(); // Superclass reference refers to the subclass object.

             B b = (B)a; // Narrowing because we are converting class A's reference type as class B's type.
             b.m1();
             b.m2();
         }
     }
     JAVA
     Copy code
     Output:
     Superclass method
     Subclass method
     Key Points to Remember:
1. If superclass reference refers to subclass object, all the methods of superclass are accessible but not subclass method.
2. If subclass reference refers to subclass object, all the methods of superclass and subclass are
accessible because subclass objects avail a copy of superclass.
3. Generalization (widening) is performed by using subclass object, only methods of superclass are accessible.
If we override methods of superclass into subclass, only subclass methods are accessible.
4. If specialization (narrowing) is performed by using superclass object, none of the superclass or subclass methods are accessible.
It is useless.
5. If narrowing is performed by using subclass object, all the methods of superclass and subclasses can be accessed.*/