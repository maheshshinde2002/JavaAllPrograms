package Collection;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HashMapFromMap {
    public static void main(String[] args) {
        HashMap<Integer,String> m=new HashMap<>();
        m.put(20,"x");
        m.put(30,"y");
        m.put(50,"z");
        m.put(70,"q");
        System.out.println(m);
        System.out.println(m.get(20));

// Iterating over keys of a hashmap using keySet() method
        for(Map.Entry me : m.entrySet()){
            System.out.println(me.getKey()+ " == " +me.getValue());

        }

//        Set set=m.entrySet();
//        System.out.println(set);

// Creating an Iterator object using iterator() method.
// entrySet is a method that is used to get view of entries of a hash map.
//        Iterator itr=set.iterator();
//        while (itr.hasNext()){
//           // System.out.println(itr.next());
//            Map.Entry entry=(Map.Entry)itr.next();
//            System.out.println(entry.getKey()+ " == " +entry.getValue());
//        }


        System.out.println("---------------------------------------");

// Iterating over entries of a map using entrySet() method.
        for (Map.Entry<Integer, String> entry : m.entrySet())
        {
            System.out.println("Id: " + entry.getKey() + ", Name: " + entry.getValue());
        }

        System.out.println("---------------------------------------");
// Iteration over map using forEach() method.
        m.forEach((k,v) -> System.out.println("Id: "+ k + ", Name: " + v));

        System.out.println("---------------------------------------");

// Using forEach() method with lambda expression to iterate over hash map.
        m.forEach((key, value) -> System.out.println(key + " = " + value));
    }
    }

