package java8.Stream;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SumOfAllNo {
    public static void main(String[] args) {
        Stream<Integer> s= Arrays.stream(new Integer[]{1,2,3,4,5,6,7,8,9});
        System.out.println("Addition of all no : "+s.reduce((a,b)->a+b));
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40);
        int sum = numbers.stream()
                .mapToInt(x -> x)
                .sum();

        System.out.println("Sum: " + sum);   // Output: 100


        Stream<Integer> s1= Arrays.stream(new Integer[]{1,2,3,4,5,6,7,8,9});
        System.out.println(s1.mapToInt(a->a).average());
        //If asked “Why does average() return OptionalDouble instead of double?”
        // Answer: Because the stream could be empty. OptionalDouble safely handles absence of a value.

        List<Integer> num = Arrays.asList(10, 20, 30, 40);
        System.out.println("Square + no greter than 100+ average  : "+num.stream()
                .map(x->x*x)
                        .filter(x->x>400).mapToInt(x->x).average());

        List<Integer> num1 = Arrays.asList(10, 11,46,79,43,26,77,99,88,44,55,33);
       List<Integer> even = num1.stream()
                .filter(x->x%2==0).collect(Collectors.toList());
        System.out.println("Even No Are : " + even);
        List<Integer> odd = num1.stream()
                .filter(x->x%2!=0).collect(Collectors.toList());
        System.out.println("Odd No Are : " + odd);

        List<Integer> n = Arrays.asList(10, 20, 30, 40,29,60,24,21);

        List<Integer> w= n.stream().map(x->String.valueOf(x))
                 .filter(x->x.startsWith("2"))
                 .map(x->Integer.valueOf(x))
                 .collect(Collectors.toList());
        System.out.println("No wich are start with 2 : "+w);

        List<Integer> n2 = Arrays.asList(10, 20, 10, 40,29,60,24,20);

        List<Integer> duplicates = numbers.stream()
                .filter(i -> Collections.frequency(n2, i) > 1)
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Duplicates: " + duplicates);

        List<Integer> l1 = Arrays.asList(10, 20, 30, 40);

        int max = numbers.stream()
                .max(Comparator.naturalOrder()).get();
        int min = numbers.stream()
                .min(Comparator.naturalOrder()).get();

        System.out.println("Max: " + max);
        System.out.println("Min: " + min);


    }
}
