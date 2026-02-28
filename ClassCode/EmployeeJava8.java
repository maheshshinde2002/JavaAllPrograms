package ClassCode;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeJava8 {
    private  int id;
    private String gender;
    private double salary;
    private String Department;
    private int age ;



    public EmployeeJava8(int id, String gender, double salary, String department,int age) {
        this.id = id;
        this.gender = gender;
        this.salary = salary;
        Department = department;
        this.age=age;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return Department;
    }

    public void setDepartment(String department) {
        Department = department;
    }

    @Override
    public String toString() {
        return "EmployeeJava8{" +
                "id=" + id +
                ",age=" + age +
                ", gender='" + gender + '\'' +
                ", salary=" + salary +
                ", Department='" + Department + '\'' +
                '}';
    }
}
class Demo{
    public static void main(String[] args) {
        List<EmployeeJava8> employees= Arrays.asList(
                new EmployeeJava8(201,"male",50000,"COMP",20),
                new EmployeeJava8(202,"female",90000,"IT",23),
                new EmployeeJava8(203,"male",55000,"COMP",33),
                new EmployeeJava8(204,"female",70000,"ENTC",28),
                new EmployeeJava8(205,"female",85000,"IT",37),
                new EmployeeJava8(206,"female",450000,"COMP",19)
        );


        //Finding male and female
        System.out.println(employees.stream().collect(Collectors.groupingBy(x->x.getGender())));

        //average salary per department
        System.out.println(employees.stream().collect(Collectors.groupingBy(x->x.getDepartment()
                ,Collectors.averagingDouble(x->x.getSalary()))));

        //Group by there age
        System.out.println(employees.stream().filter(x->x.getAge()>20&&x.getAge()<30).
                collect(Collectors.toList()));

        System.out.println(employees.stream().collect(Collectors.groupingBy(x->x.getDepartment(),
                Collectors.groupingBy(x->x.getGender(),Collectors.averagingDouble(x->x.getSalary())))));



        Map<String, Map<String,Optional<EmployeeJava8>>> fourthProblem = employees
                .stream()
                .collect(Collectors.groupingBy(EmployeeJava8::getDepartment,Collectors.groupingBy(EmployeeJava8::getGender,Collectors.minBy(Comparator.comparing(EmployeeJava8::getSalary)))));
        System.out.println(fourthProblem);
//      System.out.println(employees
//                .stream()
//               .collect(Collectors.groupingBy(EmployeeJava8::getDepartment,Collectors.groupingBy(EmployeeJava8::getGender,Collectors.minBy(Comparator.comparingDouble(EmployeeJava8::getSalary))))));

        Map<String, Double> collect = employees.stream().collect(Collectors.groupingBy(x -> x.getDepartment()
                , Collectors.averagingDouble(x -> x.getSalary())));
        System.out.println(collect);

    }
}
