package Collection;

import java.util.*;

public class MapInJava {
    public static void main(String[] args) {

        // Create a map of generic type.
        Map<Integer, String> m = new HashMap<>();
        m.put(10,"hii");
        m.put(40,"hello");
        m.put(90,"how");
        m.put(30,"fhgdf");
        System.out.println(m);

// Replacing a specified value for a specified key.
        m.replace(90, "Element");
        System.out.println(m.containsKey(10));
        System.out.println(m.containsValue("how"));
        System.out.println(m.remove(10));
        System.out.println(m);

// Iterating over entries of a map using entrySet() method.
        for (Map.Entry<Integer,String> entry : m.entrySet())
        {
            System.out.println("Roll No: " + entry.getKey() + ", Name: " + entry.getValue());
        }

    }}
/*
  //syntax to create a map object is as follows:

 Map<K, V> map = new HashMap<>(); // It create an empty map.
 Map<K, V> map = new HashMap<>(Map m); // It creates a map with initializing elements of m.
 Map<K, V> map = new HashMap<>(int initialCapacity); // It creates a map with initialization of initial capacity of HashMap.
 Map<K, V> map = new HashMap<>(int initialCapacity, float fillRatio); // It creates a map object with initializing
// both initial capacity and fill ratio of HashMap.
 */