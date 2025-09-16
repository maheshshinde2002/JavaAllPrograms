package Encapsulation;

     class Employee
    {
        private String name;
        private int id;
        private String nCompany;

        Employee(String name, int id, String nCompany)
        {
            this.id = id;
            this.name = name;
            this.nCompany = nCompany;
        }
        public String getName() {
            return name;
        }
        public int getId() {
            return id;
        }
        public String getNCompany() {
            return nCompany;
        }
    }
    public class GetterMethod {
        public static void main(String[] args)
        {
         // Create an instance of class Employee by passing argument values to its constructor.
            Employee em = new Employee("Deep", 23435, "TCS");

         // These methods will read the value of the variables only.
          // Since the return type of these methods is String, int, and String.
           // We will store the returned values using variables name, id, and nCompany of type string, int, and string.
            String name = em.getName();
            int id = em.getId();
            String nCompany = em.getNCompany();

            System.out.println("Employee's name: " +name);
            System.out.println("Employee's id: " +id);
            System.out.println("Company's name: " +nCompany);
        }
    }

