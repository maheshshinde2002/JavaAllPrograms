package Collection;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetFromSet {
    public static void main(String[] args) {

        ArrayList <Integer> A =new ArrayList<>();
        A.add(10);
        A.add(34);
        A.add(56);

        HashSet set =new HashSet(A);
        set.add("Dollar");
        set.add("Indian Rupee");
        set.add("Euro");
        set.add("Yen");
        set.add("Euro");

        System.out.println(set.size());
        System.out.println(set);
        set.remove("Yen");
        System.out.println(set);
        System.out.println(set.size());
        Iterator tr = set.iterator();
        while (tr.hasNext()){
            System.out.println(tr.next());
        }


        System.out.println(set.contains("Dollar"));
    }
}

/*
When to Use HashSet in Java?
HashSet in Java is used when

We don’t want to store duplicate elements.
We want to remove duplicate elements from the list.
HashSet is more preferred when add and remove operations are more as compared to get operations.
We are not working in a multithreading environment.
Key Points of HashSet Class

Here are the most important key points of Java HashSet:-

HashSet is an implementation class of the set interface in Java.
It stores unique elements only.
It allows null values.
It does not maintain the order of elements in which we add.
It is not thread-safe.
To create a HashSet, we need to import the java.util.HashSet package.
We can add elements to a HashSet using the add() method.
If the element is already present in the HashSet, then it will not be added again.
We can remove a specific element from a HashSet using the remove() method.
If the element is not present in the HashSet, then it will not be removed.
We can check an element exists in a HashSet or not using contains() method.
We can iterate over the elements of a HashSet using the iterator() method.
We can get the size of a HashSet using the size() method.
HashSet is not thread-safe, so we should not use it in multi-threaded applications.
HashSet has a time complexity of O(1) on average for adding an element.
We cannot use primitive data types in a hash set. So, we need to use their corresponding wrapper classes.

HashSet is more preferred when add and remove operations are more than get operations because:

HashSet is optimized for add/remove
Internally uses HashMap, which gives O(1) average time for add() and remove() (thanks to hashing).
This is much faster compared to TreeSet (O(log n)) or List (O(n) for remove).
No indexing overhea
Unlike a List, HashSet doesn’t maintain an order or index, so it avoids shifting elements during add/remove.
This makes insertion and deletion cheaper.
 */

