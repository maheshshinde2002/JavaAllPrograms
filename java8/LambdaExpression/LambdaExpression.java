package java8.LambdaExpression;

@FunctionalInterface
interface IntroToInterface{
    public void Hello();
}
@FunctionalInterface
interface AA{
    public void addition(int a,int b);
}
public class LambdaExpression {
    public static void main(String[] args) {
        IntroToInterface i1 = () ->
            System.out.println("Printing Hello");
        i1.Hello();


        // Second lambda
        AA a = (x, y) -> System.out.println(x + y);
        a.addition(20, 50);
    }
}


