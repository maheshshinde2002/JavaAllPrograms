package java8.LambdaExpression;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class removeDuplicateInteger {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(40,70,20,80,30,40,10,70);
        List<Integer> l1=list.
                stream().distinct().collect(Collectors.toList());
        System.out.println(l1);



        System.out.println("Original List: " + list);

        List<Integer> unique = new ArrayList<>();

        // Use forEach with lambda to check and add unique elements
        list.forEach(n -> {
            if (!unique.contains(n)) {
                unique.add(n);
            }
        });

        System.out.println("List without duplicates: " + unique);
    }
}
