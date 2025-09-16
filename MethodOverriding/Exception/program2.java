package MethodOverriding.Exception;

import java.io.FileNotFoundException;

class C {
        public void display()throws IndexOutOfBoundsException {
    System.out.println("prent method");
}}
class D extends C {
    public void display() throws ArrayIndexOutOfBoundsException {
        System.out.println("child method");
    }}

public class program2{
    public static void main(String[] args) {
        D d = new D();
        d.display();
    }
}
/*
RULE NO 2 :
2. If an overridden method throws an unchecked or runtime exception, then
The overriding method can throw any unchecked or runtime exception.
The overriding method can throw the same exception, which is thrown by the overridden method.
The overriding method can ignore the method level exception.

✅ 1. The overriding method can throw any unchecked or runtime exception.
Yes — it can throw any unchecked exception (RuntimeException or its subclasses), regardless of what the superclass method throws.
✅ 2. The overriding method can throw the same exception, which is thrown by the overridden method.
Yes — this is always allowed (same or subclass of exception is fine).
✅ 3. The overriding method can ignore the method-level exception.
Yes — the overriding method is not forced to declare the same exception. It can choose to throw nothing.*/