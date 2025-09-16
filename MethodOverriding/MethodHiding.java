package MethodOverriding;
class ParentClass {
    public static void display(){
        System.out.println("parent class");
    }
    void instanceMethod(){
        System.out.println("hii");
    }

}
class ChildClass  extends ParentClass {
    public static void display(){
        System.out.println("child");
    }
    public void instanceMethod(){
        System.out.println("heloo");
    }
}
public class MethodHiding {
    public static void main(String[] args) {

        ParentClass p = new ChildClass();
        p.display(); // Calling with reference. (Method hiding)
        p.instanceMethod(); // Calling with object. (Method overriding)

        ChildClass c = new ChildClass();
        c.display(); // Calling with reference.
        c.instanceMethod(); // Calling with object.

        ParentClass p1 = new ParentClass();
        p1.display(); // Calling with reference.
        p1.instanceMethod(); // Calling with object.
    }
}
