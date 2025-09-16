package java8.Stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CollectorsClassMethod {
    public static void main(String[] args) {
        List<String> cities = Arrays.asList("Mumbai", "Delhi", "Bangalore", "Chennai","Dog","Delhi","xyzpqr");
        List<String> s1=cities.stream().collect(Collectors.toList());
       // System.out.println(cities);
        System.out.println(s1);

        //toMap method
        Map<String, Integer> cityMap = cities.stream()
                .filter(x->x.length()>5)
                .collect(Collectors.toMap(e->e,s->s.length()));
        System.out.println(cityMap);
        Map<Integer, String> m1 = cities.stream()
                .collect(Collectors.toMap(s->s.length(),e->e,(a,b)->a));
        System.out.println("------------------------------------------");

        System.out.println(" rgtrhrh : "+m1);

       // groupBy method
        Map<Character,List<String>> m=cities.stream().collect(Collectors.groupingBy(x->x.charAt(0)));
        System.out.println(m);
        Map<Integer,String> m4=cities.stream().collect(Collectors.groupingBy(x->x.length(),Collectors.joining("=>")));
        System.out.println(m4);
        Map<Integer, List<String>> collect = cities.stream().collect(Collectors.groupingBy(x -> x.length(), Collectors.mapping(x -> x.toUpperCase(), Collectors.toList())));
        System.out.println(collect);
        System.out.println("------------------------------------------");

        //Partitioning method
            List<Integer> num = Arrays.asList(1, 2, 3, 4, 5, 6);
            Map<Boolean, List<Integer>> p = num.stream()
                    .collect(Collectors.partitioningBy(n -> n % 2 == 0));
            System.out.println(p);
            Map<Boolean, List<String>> p1 = cities.stream()
                .collect(Collectors.partitioningBy(n -> n.length()>5));
            System.out.println(p1);
            Map<Boolean, Long> p2 = cities.stream()
                .collect(Collectors.partitioningBy(n -> n.length()>5,Collectors.counting()));
            System.out.println(p2);
        System.out.println("------------------------------------------");


        // flatmap method
        List<List<String>> listOfLists = Arrays.asList(
                Arrays.asList("A", "B"),
                Arrays.asList("C", "D"),
                Arrays.asList("E", "F")
        );

        List<String> result = listOfLists.stream()
                .flatMap(List::stream) // Flattens list of lists into a single stream
                .collect(Collectors.toList());

        System.out.println(result);
    }
}
