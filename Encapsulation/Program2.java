package Encapsulation;
class Student2
{
    Integer id;
    public String getId()
    {
        return String.valueOf(id); // String valueOf() method converts from int to String. It converts int to String, long to String, boolean to String, character to String, float to String, double to String.
    }
    public void setId(String id)
    {
        this.id = Integer.parseInt(id); // Integer parseInt() method converts String into integer.
    }
}
public class Program2{
    public static void main(String[] args)
    {
        Student2 st = new Student2();
        st.setId("2");
        System.out.println("Student ID: " +st.getId());
    }
}
