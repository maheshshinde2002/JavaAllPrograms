package StringInJava;

import java.util.Arrays;

public class ComparingString {
    public static void main(String[] args) {
    /*    String s="hello";
        String s1= "hii";
        String s2="Hii";
        System.out.println(s.equals(s1));
        System.out.println(s.equals(""));
        System.out.println(s1.equalsIgnoreCase(s2));

        String a= "A";
        String a2="a";
        System.out.println(a.compareTo(a2));

        // String concatination
        String s4 = "Dhan";
        String s5 = "bad";
        String s6 = s4.concat(s5);
        System.out.println(s6);


        String c = "Mahesh";
        String c1 = c + " Shinde"; // uses StringBuilder internally


        String c2="hhh"+c+"ryug";
        System.out.println(c1); // Mahesh Shinde
        System.out.println(c2);

        int age = 16;
        String w = "She is " + age + " years old.";
        System.out.println(w); // Output: She is 16 years old.
        System.out.println("Age: " + age + 4);    // 16 is automatically converted in string
        System.out.println("Age: " + (age + 4));
        System.out.println(+ age + 4+"Age: ");         //20Age:          */

//Substring access

        String str = "Hello, World";
        String sub = str.substring(0, 5); // sub is "Hello".
        System.out.println(sub);
        String sub2 = str.substring(7, 12);
        System.out.println(sub2);
        String sub3 = str.substring(7); // Copies all characters from position 7 to the end of the string.
        System.out.println(sub3);

        String text = "My name is Deepak. I am 26 years old. I live in Dhanbad.";

// Split strings by the delimiter passed as an argument.
        String[] str1 = text.split("\\.");

// Display the extracted strings.
        System.out.println(Arrays.toString(str1));


    }
}
