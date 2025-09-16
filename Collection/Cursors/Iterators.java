package Collection.Cursors;
import java.util.*;

public class Iterators {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            list.add(i);
        }
        System.out.println(list);
        Iterator<Integer> itr = list.iterator();
        while (itr.hasNext()) {
            Integer i = itr.next();
            System.out.println(i);

            if (i % 2 != 0) {
                itr.remove();
            }
        }
        System.out.println(list);
    }}
