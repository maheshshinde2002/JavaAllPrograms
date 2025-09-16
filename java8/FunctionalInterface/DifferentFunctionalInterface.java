package java8.FunctionalInterface;

import java.time.LocalDateTime;
import java.util.function.*;

public class DifferentFunctionalInterface {
    public static void main(String[] args) {
        Predicate <Integer> predicate =x->(x>20);
        boolean result=predicate.test(5);
        System.out.println(result);
        BiPredicate<String ,Integer> predicate1 =(x, y)->(x.length()==y);
        boolean result1=predicate1.test("java",4);
        System.out.println(result1);

        Consumer<String> coms=e->System.out.println(e);
        coms.accept("this is java ");
        BiConsumer<Integer,Integer> coms1=(a,b)-> System.out.println(a*b);
        coms1.accept(3,4);

        Function<String,Integer> fun =e-> e.length();
        Integer result2=fun.apply("java");
        System.out.println(result2);
        BiFunction<Integer,Integer,Integer> fun1=(x,y)->x+y;
        Integer result3=fun1.apply(9,7);
        System.out.println(result3);

        Supplier<LocalDateTime> s1=()->LocalDateTime.now();
        System.out.println(s1.get());

    }

}
