package Collection.CamparatorInterface;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
//class StringLength implements Comparator<String>{
//
//    @Override
//    public int compare(String o1, String o2) {
//        return o1.length()-o2.length();
//    }
//}
//class MyCamparator implements Comparator<Integer>{
//
//    @Override
//    public int compare(Integer o1, Integer o2) {
//        return o2-o1;
//    }
//}
public class SortingExample {
    public static void main(String[] args) {
        List<Integer> al=new ArrayList<>();
        al.add(4);
        al.add(5);
        al.add(3);
        al.add(9);

        al.sort((a,b)->a-b);
        //al.sort(new MyCamparator());
        System.out.println(al);
        System.out.println("------------------");
        List<String> w=new ArrayList<>();
        w.add("banana");
        w.add("apple");
        w.add("xyz");
        w.sort((a,b)-> a.length()-b.length());
      //  w.sort(new StringLength());
        System.out.println(w);
    }
}
