package Collection;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class TreeSetFromSet {
    public static void main(String[] args) {

    // Create a tree set.
        TreeSet ts = new TreeSet<>();

// Check Set is empty or not.
        boolean empty = ts.isEmpty();
        System.out.println("Is TreeSet empty: " +empty);

// Checking the size of TreeSet before adding elements into it.
        int size = ts.size();
        System.out.println("Size of TreeSet: " +size);

// Adding elements into TreeSet.
        ts.add("India"); // ts.size() is 1.
        ts.add("USA"); // ts.size() is 2.
        ts.add("Australia"); // ts.size() is 3.
        ts.add("New zealand"); // ts.size() is 4.
        ts.add("Switzerland"); // ts.size() is 5.
        System.out.println(ts);

// Traversing elements.
        Iterator<String> itr = ts.iterator();
        while(itr.hasNext())
        {
            System.out.println(itr.next());
        }
    }
}
/*
When to Use TreeSet in Java?
TreeSet can be used when we want unique elements in sorted order.

Which is better to Use: HashSet or TreeSet?
If you want to store unique elements in sorted order then use TreeSet, otherwise, use HashSet with no ordering of elements.
 This is because HashSet is much faster than TreeSet.

Key Points of TreeSet in Java
TreeSet is a powerful data structure in Java that provides a way to store elements in a sorted order.
It does not allow duplicate elements. If we try to add a duplicate element to the TreeSet, it will be ignored.
TreeSet sorts elements in a natural order, depending on the type of elements present in it. For example,
if the TreeSet contains string objects, the natural order is alphabetical.
It is not synchronized, meaning that it is not thread-safe. Multiple threads can access the same TreeSet object concurrently.
It provides various methods for accessing and manipulating elements. Some of these methods are add(),
 remove(), contains(), first(), last(), and size().
TreeSet is faster than ArrayList and LinkedList when it comes to searching and retrieving elements.
TreeSet is slower than ArrayList and LinkedList when it comes to inserting and deleting elements,
 especially when the size of the TreeSet is large.
 */