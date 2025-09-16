package java8.LambdaExpression;

import java.util.*;
class Student{
    int id;
    String name;

    public Student(String name,int id) {
        this.name = name;
        this.id=id;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
public class ComparatorUsingLambda {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(34,56,7,8,5,4,43,3);
       Collections.sort(list,(a,b)->b-a);
        System.out.println(list);
        System.out.println("----------------------------");

        Set<Integer> set= new TreeSet<>();
        set.add(45);
        set.add(30);
        set.add(20);
        set.add(90);
        System.out.println(set);
       Set<Integer>s=new TreeSet<>((a,b)->b-a);
      s.addAll(set);
        System.out.println(s);
        System.out.println("----------------------------");


        Student s1=new Student("x",5);
        Student  s2=new Student("y",9);
        Student s3=new Student("f",2);
        Student  s4=new Student("z",7);
        List<Student> S5=new ArrayList<>();
        S5.addAll(Arrays.asList(s1,s2,s3,s4));
        System.out.println(S5);
        Collections.sort(S5,(a,b)->a.id-b.id);
        System.out.println(S5);




    }
}
