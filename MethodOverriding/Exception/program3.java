package MethodOverriding.Exception;

import java.io.FileNotFoundException;
import java.io.IOException;

class M {
    public void m1()throws FileNotFoundException {
        System.out.println("prent method");
    }
}
class N extends M{
    public void m1() throws ArrayIndexOutOfBoundsException {
        System.out.println("child method");
    }
}
public class program3 {
    public static void main(String[] args) throws FileNotFoundException{
        N n=new N();
        n.m1();
    }
}


/*
RULE 3 :
3. If the superclass method throws a checked or compile-time exception, then
Subclass method can throw an exception, which is a subclass of the superclass method’s exception.
Subclass method cannot throw the exception, which is a superclass of the superclass method’s exception.
Subclass method can throw any unchecked or runtime exception.


⚠️ Java's Rule for Checked Exceptions in Overriding:
When overriding a method, the overriding method in the subclass can only:
✅ Throw the same checked exception
✅ Throw a subclass of the exception
✅ Throw no exception at all
❌ But cannot throw a broader exception
*/