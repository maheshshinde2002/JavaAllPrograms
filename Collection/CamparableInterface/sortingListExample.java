package Collection.CamparableInterface;
import java.util.*;

public class sortingListExample {
    public static void main(String[] args) {
        List<Integer> al = new ArrayList<>();
        al.add(10);
        al.add(5);
        al.add(20);
        al.add(40);
        al.add(90);
        al.add(40);


        System.out.println("List before sorting: " + al);

        Collections.sort(al); // natural order sorting

        System.out.println("List after sorting: " + al);
    }
}
