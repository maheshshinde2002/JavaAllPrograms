package Collection;

import java.util.ArrayList;

public class arrayList {
    public static void main(String[] args) {
        ArrayList<Integer> list =new ArrayList<>();            //initial capacity is 10
        ArrayList<String> list2=new ArrayList<>(1000)    ;         //arraylist with capacity
        list.add(5);
        list.add(7);
        list.add(3);

        list.sort(null);
        System.out.println(list);
    }
}
