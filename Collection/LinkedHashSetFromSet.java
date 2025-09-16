package Collection;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class LinkedHashSetFromSet {
    public static void main(String[] args) {
        LinkedHashSet<String> set=new LinkedHashSet<>();
        System.out.println(set.size());
        set.add("A");
        set.add("G");
        set.add("Y");
        set.add("B");
        set.add("O");
        set.add(null);


// Iterating elements of LinkedHashSet using iterator() method.
        System.out.println("Iteration using iterator");
        Iterator<String> itr = set.iterator();
        while(itr.hasNext())
        {
            System.out.println(itr.next());
        }
        System.out.println();

// Iterating elements of LinkedHashSet using enhanced for loop
        System.out.println("Iteration using enhanced for loop");
        for (String s : set)
            System.out.print(s + " ");
        System.out.println();
    }
}
/*
 Let’s write a Java program where we will add custom objects of type Student into LinkedHashSet and iterate it. Look at the following program code.

public class Student {
  String name;
  int id;
  String city;

Student(String name, int id, String city){
    this.name = name;
    this.id = id;
    this.city = city;
  }
}
import java.util.LinkedHashSet;
public class StudentInfo {
public static void main(String[] args)
{
   LinkedHashSet<Student> lhset = new LinkedHashSet<Student>();

// Creating objects of Students.
   Student st1 = new Student("John", 2345, "New York");
   Student st2 = new Student("Deep", 1234, "Dhanbad");
   Student st3 = new Student("Ricky", 7583, "Cape Town");

// Adding elements (object references) into LinkedHashSet.
   lhset.add(st1);
   lhset.add(st2);
   lhset.add(st3);

// Traversing linked hash set.
   for(Student s:lhset){
      System.out.println("Name: " +s.name+" "+ "Id: " +s.id+" "+"City: "+s.city);
   }
  }
}
JAVA
Copy code
Output:
      Name: John Id: 2345 City: New York
      Name: Deep Id: 1234 City: Dhanbad
      Name: Ricky Id: 7583 City: Cape Town

      Key Points of LinkedHashSet Class
Here are the most important key points of LinkedHashSet in Java:

LinkedHashSet is an ordered variant of HashSet that internally uses a linked list to store the elements in the set.
It combines the properties of both Set and LinkedList.
LinkedHashSet stores unique elements only, it does not allow duplicate elements in the set.
It maintains the insertion order of elements, i.e., the order in which elements were added to the set.
LinkedHashSet implements the set interface, meaning that it inherits all the methods of the set interface,
 such as add(), remove(), contains(), and size().
It also implements the Serializable and Cloneable interfaces.
It provides several methods to manipulate the elements in the set, such as add(), addAll(), remove(), removeAll(),
 retainAll(), contains(), size(), isEmpty(), clear(), toArray(), iterator(), spliterator(), stream(), parallelStream(), and toString().
 */
