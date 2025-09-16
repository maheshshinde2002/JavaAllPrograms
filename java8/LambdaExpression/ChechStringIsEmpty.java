package java8.LambdaExpression;

import java.util.Locale;

interface B{
    void isEmpty1(String x);
}
public class ChechStringIsEmpty {
    public static void main(String[] args) {
     B b=x-> {
         System.out.println(x.isEmpty());
         System.out.println(x.toUpperCase());
         System.out.println(x.toLowerCase());
     };
     b.isEmpty1("Java");
    }
}
