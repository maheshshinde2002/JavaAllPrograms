package StringInJava;

public class CreateString {
    public static void main(String[] args) {
        /* String s1 = new String("Java");
        String s2 = new String("Java");

       // using literal
        String s="hello";
        String a="hello";
        System.out.println(s == a);
        System.out.println(s.hashCode());
        System.out.println(a.hashCode());
        String b =s.concat("hii");
        System.out.println(b);
        String c="hellohii";
        System.out.println(b.hashCode());
        System.out.println(c.hashCode());


        // Using new Operator
        String s="hello";
        String a="hello";
        System.out.println(s1 == s2);       // false (different heap objects)
        System.out.println(s1.equals(s2));  // true  (content is same)


        String a1=new String("xyz");
        String a2="xyz";
        System.out.println(a1.equals(a2));
        // Hashcodes
        System.out.println("a1.hashCode(): " + a1.hashCode());
        System.out.println("a2.hashCode(): " + a2.hashCode());

        // immutability of string
        // Creating a sting literal object with content.
        String s = "hello";
        // Calling concat() method to add string at the end.
        s.concat("world");
        System.out.println(); // It will print "hello" because string is an immutable object.
        s1=s.concat("fhef");
        System.out.println(s);  */


        //difference between == and equals() method in java
        String s1 = "Mahesh";
        String s2 = "Mahesh";
        String s3 = new String("Mahesh");
        System.out.println(s1 == s2); // true  (both point to same object in String pool)
        System.out.println(s1 == s3); // false (s3 points to new object in heap)

        String s = "Mahesh";
        String s22 = new String("Mahesh");

        System.out.println(s1.equals(s2)); // true (content is same)
        

    }
}
