package Collection.Cursors;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class linkedList1 {
    public static void main(String[] args) {
        // Create a LinkedList object of string type.
        LinkedList cities = new LinkedList();

        // Adding elements of only string type.
        cities.add("New York");
        cities.add("Moscow");
        cities.add("Sydney");
        cities.add("London");

        System.out.println(cities);

        cities.set(1, "Dhanbad");
        System.out.println(cities);

        System.out.println(cities.get(1));

        cities.remove(2);
        System.out.println(cities);

        cities.removeFirst();

        cities.removeLast();
        System.out.println(cities);


//        There are five ways in which LinkedList can be iterated in Java. They are as follows:
//        1.For loop
//        2.Advanced For loop
//        3.While loop
//        4.Iterator
//        5.ListIterator


        LinkedList<String> list = new LinkedList<String>(); // an empty list.
        list.add("Red");
        list.add("Yellow");
        list.add("Green");
        list.add("White");

        // using for loop
        System.out.println("For loop : ");
        for (int i = 0; i < list.size(); i++) {
            Object element = list.get(i); // Return type of get() method is an Object.
            System.out.println(element);
        }

        // using while loop
        System.out.println("While loop : ");

        int num = 0;
        while (list.size() > num) {
            System.out.println(list.get(num));
            num++;
        }

        // using advanced for each loop

        System.out.println("**Advanced For loop**");
        for (String str : list) {
            System.out.println(str);
        }


        // Iterating using Iterator.
        System.out.println("**Using Iterator**");
        Iterator<String> itr = list.iterator();
        while(itr.hasNext())
        {
            Object obj = itr.next();
            System.out.println(obj);
        }


        // Iterating using ListIterator.

        ListIterator<String> litr = list.listIterator();
        System.out.println("Interating in forward direction");
        while(litr.hasNext())
        {
            Object obj = litr.next();
            System.out.println(obj);
        }

        System.out.println("Interating in backward direction");

        while(litr.hasPrevious())
        {
            Object obj = litr.previous();
            System.out.println(obj);
        }
    }}

