package java8.LambdaExpression;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class sortStringAlphabetically {
    public static void main(String[] args) {
        List<String> s= Arrays.asList("yrt","abc","rt","sd","zz","xx","A");
        System.out.println("Before Sorting: " + s);
        Collections.sort(s, (a, b) -> a.compareTo(b));
        System.out.println("After Sorting (Alphabetical) In Ascending : " + s);
        Collections.sort(s, (a, b) -> b.compareTo(a));
        System.out.println("After Sorting (Alphabetical) In Descending : "+s);


}}
