package Inheritance.SingleLevel;
// single level inheritance
class Library {
    int id;

    Library(int id) {
        this.id = id;
    }
}

class Student extends Library {
    String name;

    Student(int id, String name) {
        super(id);
        this.name = name;
    }

}
public class Program5{
    public static void main(String[] args) {
        Student student = new Student(1, "Pintu");
        System.out.println("Id = " + student.id + " Student Name = " + student.name);
    }
}
