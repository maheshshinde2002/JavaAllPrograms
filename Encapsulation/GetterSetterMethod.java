package Encapsulation;

class Person
    {
        // Declare instance variables as private.
        private String name;
        private int age;

        // Create getter methods for each variable.
        public String getName() {
            return name;
        }
        public int getAge() {
            return age;
        }
        // Create setter methods for each variable.
        public void setName(String name) {
            this.name = name;
        }
        public void setAge(int age) {
            this.age = age;
        }
    }
    public class GetterSetterMethod {
        public static void main(String[] args)
        {
// Create an object of class Person.
            Person p =  new Person();
// Call setter methods and set the values.
            p.setName("Jack");
            p.setAge(20);

// Call getter methods.
            String n = p.getName();
            int a = p.getAge();

// Print name and age on the console.
            System.out.println("Name: " +n);
            System.out.println("Age: " +a);
        }

}
