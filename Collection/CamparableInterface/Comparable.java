package Collection.CamparableInterface;

import java.util.ArrayList;
import java.util.Collections;

class Student implements Comparable <Student> {

        int rollno;
        String name ;
        int age;
        Student(int rollno , String name , int age){
           this.rollno=rollno;
           this.name=name;
           this.age=age;
        }

    @Override
    public String toString() {
        return "Student{" +
                "rollno=" + rollno +
                ", name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    @Override

        public int compareTo(Student st)
        {
            // Logic for sorting elements in ascending order.
            if(rollno == st.rollno)
                return 0;
            else if(rollno > st.rollno)
                return 1;
            else
                return -1;
        }

     public static void main(String[] args) {
       Student s1=new Student(5,"a",20);
       Student s2 =new Student(2,"b",18);
       Student s3 = new Student(3,"c",21);

         ArrayList<Student> a=new ArrayList<>();
         a.add(s1);
         a.add(s2);
         a.add(s3);
         System.out.println(a);
         Collections.sort(a);
         for(Student st:a){
             System.out.println(st.name+" "+st.rollno+" "+st.age);
         }
     }
}
