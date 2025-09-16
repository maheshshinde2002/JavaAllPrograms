package java8.LambdaExpression;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
//
//interface C{
//    void m1(List<Integer>list);
//}
public class EvenOdd {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(34,6,75,43,23,8,90,10);

        List<Integer>even =list.stream().filter(x->x%2==0).collect(Collectors.toList());
        System.out.println("Even no from list :" +even);

        List<Integer>odd =list.stream().filter(x->x%2==0).collect(Collectors.toList());
        System.out.println("Odd no from list :" +odd);

    }
}
