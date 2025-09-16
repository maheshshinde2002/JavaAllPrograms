package Collection.CamparableInterface;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

class Employee implements Comparable<Employee>{
    String name ;
    private  int age;
    private  int salary;

    public Employee(int age, int salary,String name) {
        this.age = age;
        this.name = name;
        this.salary = salary;

    }


    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", salary=" + salary +
                '}';
    }

    @Override
    public int compareTo(Employee o) {
         return this.age-o.age;
//        return this.salary-o.salary;
    }
}

public class EmployeeSorting {
    public static void main(String[] args) {
        List<Employee> a=new ArrayList<>();

        Employee e1=new Employee(12,300000,"x");
        Employee e2=new Employee(15,345500,"y");
        Employee e3=new Employee(11,700000,"z");
        Employee e4=new Employee(18,100000,"f");
        a.add(e1);
        a.add(e2);
        a.add(e3);
        a.add(e4);
        System.out.println("Before Sortimg  : " +a);

        Collections.sort(a);
        System.out.println("After Sorting : " + a);




    }
}
