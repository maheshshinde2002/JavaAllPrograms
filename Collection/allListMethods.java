package Collection;

import java.util.ArrayList;
import java.util.List;

public class allListMethods {
    public static void main(String[] args) {
        List al =new ArrayList();
        al.add("a");
        al.add("b");
        al.add(5);

        al.add(2,"abc");
        System.out.println(al);
        List<String > list2=new ArrayList<>();
        list2.add("hjf");
        list2.add("jgh");
        list2.add("bcv");
        System.out.println(list2);
        al.addAll(list2);
        System.out.println(al);
        al.addAll(1,list2);
        System.out.println(al);
        System.out.println("index of abc : " +al.indexOf("abc"));
        System.out.println(" fourthj element is : " + al.get(4));
        System.out.println("remove 5 from list : " +al.remove(6) );
        System.out.println(al);




//        following are some collection methods
        System.out.println("List2 Contains bcv : "+list2.contains("bcv"));
        System.out.println("al contain list2 or not : "+al.containsAll(list2));
        System.out.println(" al aquals to lits2 : "+al.equals(list2));
        System.out.println(" return hashcode of list2 : "+list2.hashCode());
        System.out.println(" checking list2 is empty or not "+list2.isEmpty());
        System.out.println("return size of list2 : " +list2.size());

    }
}

//Methods of Collection Interface in Java
//The Collection interface consists of a total of fifteen methods for manipulating elements in the collection. They are as follows:
//
// 1. add(): This method is used to add or insert an element in the collection. The general syntax for add() method is as follow:
//add(Object element) : boolean
//If the element is added to the collection, it will return true otherwise false, if the element is already present and the collection doesn’t allow duplicates.
//2. addAll(): This method adds a collection of elements to the collection. It returns true if the elements are added otherwise returns false. The general syntax for this method is as follows:
//
//addAll(Collection c) : boolean
//3. clear(): This method clears or removes all the elements from the collection. The general form of this method is as follows:
//
//clear() : void
//This method returns nothing.
//
//        4. contains(): It checks that element is present or not in a collection. That is it is used to search an element. The general for contains() method is as follows:
//
//contains(Object element) : boolean
//This method returns true if the element is present otherwise false.
//
//        5. containsAll(): This method checks that specified a collection of elements are present or not. It returns true if the calling collection contains all specified elements otherwise return false. The general syntax is as follows:
//
//containsAll(Collection c) : boolean
//6. equals(): It checks for equality with another object. The general form is as follows:
//
//equals(Object element) : boolean
//7. hashCode(): It returns the hash code number for the collection. Its return type is an integer. The general form for this method is:
//
//hashCode() : int
//8. isEmpty(): It returns true if a collection is empty. That is, this method returns true if the collection contains no elements.
//
//isEmpty() : boolean
//9. iterator(): It returns an iterator. The general form is given below:
//
//iterator() : Iterator
//10. remove(): It removes a specified element from the collection. The general syntax is given below:
//
//remove(Object element) : boolean
//This method returns true if the element was removed. Otherwise, it returns false.
//
//        11. removeAll(): The removeAll() method removes all elements from the collection. It returns true if all elements are removed otherwise returns false.
//
//removeAll(Collection c) : boolean
//12. retainAll(): This method is used to remove all elements from the collection except the specified collection. It returns true if all the elements are removed otherwise returns false.
//
//retainAll(Collection c) : boolean
//13. size(): The size() method returns the total number of elements in the collection. Its return type is an integer. The general syntax is given below:
//
//size() : int
//14. toArray(): It returns the elements of a collection in the form of an array. The array elements are copies of the collection elements.
//
//toArray() : Object[]
//15. Object[ ] toArray(): Returns an array that contains all the elements stored in the invoking collection. The array elements are the copies of the collection elements.
//
//toArray(Object array[]) : Object[]