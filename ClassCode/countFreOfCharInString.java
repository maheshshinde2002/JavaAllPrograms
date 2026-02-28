package ClassCode;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class countFreOfCharInString {


public static void main(String[] args) {

    String s = "programming";
    char[] c = s.toCharArray();

    Map<Character, Integer> map = new HashMap<>();

    for (int i = 0; i < c.length; i++) {

        if (map.containsKey(c[i])) {
            map.put(c[i], map.get(c[i]) + 1);
        } else {
            map.put(c[i], 1);
        }
    }

    for (Map.Entry<Character, Integer> entry : map.entrySet()) {
        System.out.println(entry.getKey() + " -> " + entry.getValue());
    }

    map.forEach((key, value) ->
            System.out.println(key + " -> " + value)
    );




   /* //using java8 streams

    Map<Character, Long> list =
            s.chars()
                    .mapToObj(c -> (char) c)
                    .collect(Collectors.groupingBy(
                            c -> c,
                            Collectors.counting()
                    ));

    System.out.println(list);*/

}}