package Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public class SetInJava {
    public static void main(String[] args) {
        // Create a generic set object of type String.
        Set<String> s = new HashSet<String>();
// Find out the size of set using set() method.
        int size = s.size();
        System.out.println("Size before adding elements: " +size);

// Adding elements to set.
        s.add("Orange"); // s.size()is 1.
        s.add("Red"); // s.size() is 2.
        s.add("Blue"); // s.size() is 3.
        s.add("Yellow"); // s.size() is 4.
        s.add("Green"); // Now s.size() is 5.
        s.add(null);
        s.add(null);             // Duplicate null element. Therefore, set allow only one null element
        System.out.println(s);

// Call contains() method to search an element.
        boolean search = s.contains("Red"); // Returns false because A is not present in the set.
        System.out.println("Is Element Red present in set: " +search);
        if(s.contains("Red"))
        {
            System.out.println("Red is present in set.");
        }
        else {
            System.out.println("Red is not present in set.");
        }
        int hashcode = s.hashCode();
        System.out.println("HashCode value: " +hashcode);

        /*
        following are ways to iterate element in the set
        Using Iterator
        Using Enhanced for loop
        Using forEach() from Java 1.8
        With Stream API in Java 8

         */

        Iterator<String> itr = s.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
            //s.add("Grapes"); // Adding element during iteration. It will throw ConcurrentModificationException.
        }

      // Applying enhanced for loop to iterate over set.
        System.out.println("Applying enhanced for loop to iterate over set : ");
        for(String it:s)
        {
            System.out.println(it);
        }

        //Iterating Set using forEach loop in Java 1.8?
        System.out.println("Iterating using forEach loop in Java 1.8");
        s.forEach(System.out::println);
    }
}

