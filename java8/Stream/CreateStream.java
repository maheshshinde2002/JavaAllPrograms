package java8.Stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CreateStream {
    public static void main(String[] args) {
        List<String> list =  Arrays.asList("Apple","banana","cherry","Dog","Akash");
        Stream<String> stream=list.stream();

        String [] array={"apple","banana","cherry"};
        Stream<String> myStream= Arrays.stream(array);
        stream.forEach(System.out::println);

        Stream<Integer> Istream=Stream.of(1,2,3,4,5,6,6);

        Stream<Integer> limit =Stream.iterate(0,n->n+1).limit(100);
        //if we want to do iteration then we use this way

        //if we want to generate value then we use this ways generate use the supplier method;
        Stream<Integer> Limit1=Stream.generate(()->(int)Math.random()*100).limit(5);


        //Different types of operation on stream :
        List<String> result = list.stream()
                .filter(name -> name.startsWith("A"))
                .toList();
        System.out.println(result);  // prints all names in one line as a list

        List<String> r=list.stream()
                .map(x->x.toUpperCase())
                .toList();
        System.out.println(r);

        list.stream().forEach(name -> System.out.println(name));

        List<String> r1 = list.stream()
                .filter(name -> name.startsWith("D"))
                .collect(Collectors.toList());

        System.out.println(r1);

        list.stream().sorted().forEach(x-> System.out.println(x));

        List<Integer> num = Arrays.asList(1, 2, 3, 4, 5,6,4,2,90);
        int sum = num.stream()
                .reduce(0, (a, b) -> a + b);
        System.out.println("Sum: " + sum);
        System.out.println( num.stream().count());
        num.stream().skip(2).limit(5).forEach(x-> System.out.println(x));

        System.out.println(list.stream().findFirst().orElse("No name"));
        System.out.println(list.stream()
                .anyMatch(name -> name.startsWith("D")));

        System.out.println(list.stream()
                .collect(Collectors.groupingBy(name -> name.charAt(0))));

        System.out.println("Sequential:");
        num.stream()
                .forEach(n -> System.out.println(Thread.currentThread().getName() + " -> " + n));

        System.out.println("\nParallel:");
        num.parallelStream()
                .forEach(n -> System.out.println(Thread.currentThread().getName() + " -> " + n));


    }
}
