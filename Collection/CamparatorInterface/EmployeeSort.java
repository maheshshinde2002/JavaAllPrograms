package Collection.CamparatorInterface;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EmployeeSort {
    String name;
    int age;

    public EmployeeSort(int age, String name) {
        this.age = age;
        this.name = name;
    }

    @Override
    public String toString() {
        return "EmployeeSort{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static void main(String[] args) {
        List<EmployeeSort> al = new ArrayList<>();
        al.add(new EmployeeSort(20, "x"));
        al.add(new EmployeeSort(45, "y"));
        al.add(new EmployeeSort(10, "e"));
        al.add(new EmployeeSort(42, "z"));

        Collections.sort(al, (o1, o2) ->
                (o2.getAge() - o1.getAge()));


        System.out.println("Sorted Employees by Age (Descending):");
        for(EmployeeSort emp :al){
            System.out.println(emp);
        }

        Collections.sort(al, (o1, o2) -> (o1.getAge() % 10) - (o2.getAge() % 10));
        System.out.println("\nSorted Employees by Last Digit of Age (Ascending):");
        for (EmployeeSort emp : al) {
            System.out.println(emp);
        }



}}