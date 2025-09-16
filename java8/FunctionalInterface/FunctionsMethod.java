package java8.FunctionalInterface;

import javax.sound.sampled.Line;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class FunctionsMethod {
    public static void main(String[] args) {
        Function<String,Integer> s1=x->x.length();
        System.out.println(s1.apply("java"));

        Function<String,String> f=x->x.toUpperCase();
        Function<String,String>f1=x->x.substring(0,2);
        Function<String, String> stringStringFunction = f.andThen(f1);
        System.out.println(stringStringFunction.apply("vipul"));
        System.out.println(f.andThen(f1).apply("hrtghg"));
        System.out.println(f.compose(f1).apply("hrtghg"));

        Function<String,String> f4=Function.identity();
        System.out.println(f4.apply("java"));

        Consumer<String> c=x-> System.out.println(x);
        System.out.println();

        Supplier<Integer> a=()->2;
        System.out.println(a.get());

    }
}
