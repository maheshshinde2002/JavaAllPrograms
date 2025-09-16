package java8.FunctionalInterface;

import java.util.function.Predicate;

public class PredicateMethod {
    public static void main(String[] args) {
        Predicate<Integer> p1=x->x>50;
        System.out.println(p1.test(40));

        Predicate<String> s=x->x.toLowerCase().startsWith("s");
        System.out.println(s.test("sagar"));

        // and() method  in predicate

        Predicate<String> s2=x->x.charAt(x.length()-1)=='r';
        Predicate<String>s3=s.and(s2);
        Predicate<String>s4=s.or(s2);
        System.out.println(s3.test("sagar"));
        System.out.println(s3.test("sagar"));
        System.out.println(s2.negate().test("s"));
    }
}
