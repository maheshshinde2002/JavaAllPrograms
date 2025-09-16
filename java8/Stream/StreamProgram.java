package java8.Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamProgram {

    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(45, 20, 500, 5068754, 452, 45, 6, 7, 567, 354, 52,20,6);
        List<Integer> collect = list.stream().filter(x -> x % 2 == 0).distinct().sorted().collect(Collectors.toList());
        System.out.println(collect);

        //Descending order we use comparator
        List<Integer> collect2 = list.stream().filter(x -> x % 2 == 0).distinct().sorted((a,b)->b-a).collect(Collectors.toList());
        System.out.println(collect2);

        List<Integer> mapedList = collect.stream().map(x -> x / 2).collect(Collectors.toList());
        System.out.println(mapedList);
        List<Integer> collect1 = list.stream().filter(x -> x % 5==0).collect(Collectors.toList());
        System.out.println(collect1);

        // using limit and skip
        List<Integer> paging = collect.stream()
                .skip(2)
                .limit(3)
                .toList();

        System.out.println(paging);

        List<Integer> collect3 = Stream.iterate(0, x -> x + 1).
                limit(101).
                skip(1).
                filter(x->x%2==0).
                map(x -> x * 5).
                sorted().
                collect(Collectors.toList());
        System.out.println(collect3);



        List<Integer> list1 = Arrays.asList(10, 15, 20, 25);

        List<Integer> result = list1.stream()
                .filter(x -> x % 2 == 0)
                .peek(x -> System.out.println("After filter: " + x))
                .map(x -> x * 2)
                .peek(x -> System.out.println("After map: " + x))
                .collect(Collectors.toList())
                ;

        System.out.println("Final Result: " + result);

        List<Integer> nums = Arrays.asList(10, 15, 20, 25, 30);
        nums.stream()
                .filter(x -> x % 2 == 0)
                .forEach(x -> System.out.println("Even: " + x));




        /*list.stream()
                .filter(x -> x > 10)
                .forEach(x -> System.out.println("Inside: " + x)) // TERMINAL
                .map(x -> x * 2) // ❌ This won't compile, because stream already ended
                .collect(Collectors.toList());


                   No, you cannot use forEach() in the middle of a stream pipeline.
                   forEach() is a terminal operation → it ends the stream, so nothing can come after it.


        If you want to use forEach for printing
        Put it at the end:
        list.stream()
                .filter(x -> x > 10)
                .map(x -> x * 2)
                .forEach(System.out::println); // terminal

*/
    }
}
