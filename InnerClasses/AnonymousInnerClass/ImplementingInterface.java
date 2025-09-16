package InnerClasses.AnonymousInnerClass;

    interface Animal {
        void sound();
    }

     class TestInterfaceAnon {
        public static void main(String[] args) {
            // Anonymous inner class IMPLEMENTING an interface
            Animal dog = new Animal() {
                public void sound() {
                    System.out.println("Dog barks");
                }
            };

            dog.sound(); // Output: Dog barks
        }
}
   /* Restriction on Anonymous Inner class
    An anonymous inner class also has the same restriction as to the local inner class with respect to its members.
    Anonymous inner class cannot be declared as public, private, protected, or static in Java.
    It cannot access local variables of its enclosing scope that are not declared as final or effectively final.
    Inside anonymous inner classes, we cannot define any static variables, methods, or static blocks except for static final constant.
    We cannot create more than one object of the anonymous inner class in Java.
    Since an anonymous inner class has no name. Therefore, we cannot declare a constructor for it within the class body.

    Difference between Normal/Regular class and Anonymous Inner class
The important difference between a normal class and an anonymous inner class in Java is as follows:
1. A normal Java class can implement any number of interfaces simultaneously but an anonymous inner
class can implement only one interface at a time.
2. A normal Java class can extend a class and can implement any number of interfaces simultaneously
but an anonymous inner class can extend a class or can implement an interface but not both simultaneously.
3. In a normal Java class, we can define any number of constructors but in an anonymous inner class,
 we cannot write any constructor explicitly (because the name of the class and name of the constructor must be the same but anonymous inner class not having any name).




    */
