package java8.LambdaExpression;

import java.util.Arrays;
import java.util.List;

public class AverageOfDouble {
    public static void main(String[] args) {
        List<Double> d= Arrays.asList(34.5,56.3,90.8,456.0);
       double d1=d.stream()
               .mapToDouble(n -> n)
                .average()
               .orElse(0.0);

        System.out.println(d1);
    }
}
