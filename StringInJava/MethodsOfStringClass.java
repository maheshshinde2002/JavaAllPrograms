package StringInJava;

public class MethodsOfStringClass {
    public static void main(String[] args) {

        //isEmpty method
        String str = ""; // Empty string.
        boolean isEmpty1 = str.isEmpty();
        System.out.println("Is String empty: " +isEmpty1);
        String str2 = " ";
        boolean isEmpty2 = str2.isEmpty();
        System.out.println("Is String empty: " +isEmpty2);

        // length method
        String s = "Hello";
        System.out.println(s.length());

        // trim method
        String str1 = new String(" Scientech Easy ");
        System.out.println("Original string: " +str1);
        // Removing space from beginning and end.
        String trimElement = str1.trim();
        System.out.println(trimElement);

        //replace method
        String s7 = "Programming";
        String s1 = s7.replace('m', 'n');
        System.out.println("str.replace('m', 'n'): " +s1);

        //charAt method in string
        System.out.println(s7.charAt(4));

        //contains method

        String str5 = new String("I love Java");
        boolean str6 = str5.contains("Love");
        boolean str8 = str5.contains("Java");
        System.out.println("str2: " +str6);
        System.out.println("str3: " +str8);

        //startWidth and endsWidth
        String st = "Technology";
        boolean x = st.startsWith("c");
        System.out.println("str.startsWith(): " +x);
        boolean y = st.endsWith("y");
        System.out.println("str.endsWith(): " +y);

        String r = "Programming";
        int x1 = r.indexOf("m");
        System.out.println("str.indexOf(): " +x1);
        System.out.println("str.lastIndexOf(): " +r.lastIndexOf("g"));

    }
}
