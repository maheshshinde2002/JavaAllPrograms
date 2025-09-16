package ClassCasting;

     class A {
        void m1() {
            System.out.println("Superclass method");
        }
    }
     class B extends A{
        void m2() {
            System.out.println("Subclass method");
        }
    }
    public class Upcasting {
        public static void main(String[] args)
        {
            A a; // a is a superclass reference variable.
            a = (A)new B(); // generalization (widening) because a is referring to a subclass object.
            a.m1();
        }
    }
     /*Now you can observe that we have called the m1() method of superclass but we are unable to call m2() method of subclass.
     This is because if we call m2()
     method as a.m2();, java compiler would generate an error message during compilation time.
     So, in generalization, we can access all the methods of superclass but not subclass methods.
     Suppose we override superclass method into subclass as shown in the below program 2, it is possible
     to access subclass method but not superclass method*/


/*if we override the method m1 in subclass then
     Even though the actual object is of type B, Java looks at the reference type (A) to resolve which methods can be
     called (this is called static binding for non-overridden methods).
     If m1() was overridden in class B, then the B version would be called due to dynamic method dispatch (runtime polymorphism).
     Even though the reference type is A, the actual object is B. Because m1() is overridden,
      Java uses runtime polymorphism to call the B version of m1().
 */