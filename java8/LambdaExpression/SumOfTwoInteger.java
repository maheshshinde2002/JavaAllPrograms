package java8.LambdaExpression;
@FunctionalInterface
  interface A{
    public void sum(int a,int b);
}
public class SumOfTwoInteger {
    public static void main(String[] args) {
        A c=(a,b)-> System.out.println(a+b);
        c.sum(30,29);
    }
}
