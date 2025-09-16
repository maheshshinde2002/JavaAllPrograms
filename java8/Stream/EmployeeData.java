package java8.Stream;

import java.util.*;
import java.util.stream.Collectors;

import static java.util.Arrays.stream;

public class EmployeeData {

    private int id;
    private String name;
    private int age;
    private String departNames;
    private String address;
    private double salary;
    private String gender;


    public EmployeeData(int id, String name, int age, String departNames, String address, double salary, String gender) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.departNames = departNames;
        this.address = address;
        this.salary = salary;
        this.gender = gender;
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDepartNames() {
        return departNames;
    }

    public void setDepartNames(String departNames) {
        this.departNames = departNames;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "EmployeeData{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", departNames='" + departNames + '\'' +
                ", address='" + address + '\'' +
                ", salary=" + salary +
                ", gender='" + gender + '\'' +
                '}';
    }
}

class Demo{
    public static void main(String[] args) {
        List<EmployeeData> employees = Arrays.asList(
                new EmployeeData(1, "Abraham", 29, "IT", "Mumbai", 20000, "Male"),
                new EmployeeData(2, "Mary", 27, "Sales", "Chennai", 25000, "Female"),
                new EmployeeData(3, "Joe", 28, "IT", "Chennai", 22000, "Male"),
                new EmployeeData(4, "John", 29, "Sales", "Gurgaon", 29000, "Male"),
                new EmployeeData(5, "Liza", 25, "Sales", "Bangalore", 32000, "Female"),
                new EmployeeData(6, "Peter", 27, "Admin", "Mumbai", 31500, "Male"),
                new EmployeeData(7, "Harry", 30, "Research", "Kochi", 21000, "Male")
        );

        System.out.println(employees.stream().filter(x -> x.getName().startsWith("A")).collect(Collectors.toList()));

        Map<String, List<EmployeeData>> deptWithEmployee = employees.stream().collect(Collectors.groupingBy(EmployeeData::getDepartNames));
        System.out.println("Group employees by department names \n" + deptWithEmployee);

        System.out.println("Total No Of Employee :  " + employees.stream().count());

        System.out.println(" maximum age is  : " + employees.stream().mapToInt(x -> x.getAge()).max());

        Set<String> allDepartmentNames = employees.stream().map(EmployeeData::getDepartNames).collect(Collectors.toSet());
        System.out.println("Name of all department " + allDepartmentNames);

        System.out.println("Name of all department : " + employees.stream().map(x -> x.getDepartNames()).distinct().collect(Collectors.toList()));

        System.out.println(employees.stream().collect(Collectors.groupingBy(x->x.getDepartNames() ,Collectors.counting())));

        System.out.println(employees.stream().filter(x->x.getAge()<27).collect(Collectors.toList()));

        System.out.println(employees.stream().filter(x->x.getAge()<30&&x.getAge()>27).collect(Collectors.toList()));

        System.out.println(employees.stream().collect(Collectors.groupingBy(x->x.getGender(),Collectors.averagingInt(x->x.getAge()))));

        System.out.println(employees.stream().collect(Collectors.groupingBy(x->x.getDepartNames(),Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).get());

        employees.stream().filter(x->x.getDepartNames().equals("Chennai")).sorted(Comparator.comparing(x->x.getName()));



    }}
