package java8.FunctionalInterface;

@FunctionalInterface
interface Demo1{
    public void Display();
}
public class FunctionalInterfaceAnonymousClass {
    public static void main(String[] args) {
        Demo1 d=new Demo1() {
            @Override
            public void Display() {
                System.out.println("Hello");
            }
        };
        d.Display();
    }
}
