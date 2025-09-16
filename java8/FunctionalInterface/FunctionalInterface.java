package java8.FunctionalInterface;

@FunctionalInterface
 interface FunctionalInterface1 {
   public int hello(int x);
}
class MyClass implements FunctionalInterface1 {
    @Override
    public int hello(int x) {
        System.out.println("Hello from class, input = " + x);
        return x + 10;
    }
}
class Demo{
    public static void main(String[] args) {

        FunctionalInterface1 f2= new MyClass();
        f2.hello(6);


        FunctionalInterface1  f1 = (x)->x*x;
        int value =f1.hello(5);
        System.out.println(value);
    }
}
