package Collection.Cursors;

import java.util.ArrayList;
import java.util.ListIterator;

public class ListIterators1 {
    public static void main(String[] args) {
        ArrayList<String> list =new ArrayList<>();
        list.add("xyz");
        list.add("pqr");
        list.add("mnl");

        System.out.println(list);
        ListIterator<String> al=list.listIterator();
        while (al.hasNext()){
            System.out.println(al.next());
        }
        System.out.println("-------------------------------------");
        while (al.hasPrevious()){
            System.out.println(al.previous());
        }
        list.remove("xyz");
        System.out.println(list);
        list.set(1,"abc");
        System.out.println(list);

    }
}
