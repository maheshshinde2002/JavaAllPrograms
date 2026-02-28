package StringInJava;

public class StringBufferExample {
    public static void main(String[] args) {
        StringBuffer sb=new StringBuffer();
        System.out.println(sb.capacity());
        sb.append("hello java developers");
        System.out.println(sb.capacity());
        System.out.println(sb);
        System.out.println(sb.length());

        System.out.println(sb.indexOf("v"));
        System.out.println(sb.lastIndexOf("a"));
        System.out.println(sb.insert(3,"ehefgtjg"));
        System.out.println(sb.replace(8,10,"rfhrjf"));
        System.out.println(sb.reverse());
        System.out.println(sb.subSequence(3,8));
        System.out.println(sb.substring(15));
        System.out.println();
        StringBuffer sb1 = new StringBuffer();
        int length = sb1.length();
        int capacity = sb1.capacity();

        System.out.println("Before adding any character:");
        System.out.println("Length = " +length); // length = 0
        System.out.println("Default initial capacity =  " +capacity); // Capacity = 16

// Adding 16 characters in the existing string buffer object.
        sb1.append("abcdefghijklmnop");

        System.out.println("After adding 16 characters:");
        System.out.println("Length =  " +sb1.length()); // now length is 16.
        System.out.println("Capacity =  " +sb1.capacity()); // still capacity is 16.

// Now add the 17th character in the existing string buffer object.
        sb1.append("q");

        System.out.println("After adding 17th character:");
        System.out.println("Length =  " +sb1.length()); // length is 17
        System.out.println("Capacity =  " +sb1.capacity()); // capacity is 34

// Add 17 characters to the existing object.
        sb1.append("abcdefghijklmnopq"); // 17 characters. So, total = 34 characters.

// Adding 35th character.
        sb1.append("r");

        System.out.println("After adding 35th character:");
        System.out.println("Length =  " +sb1.length()); // length is 35
        System.out.println("Capacity =  " +sb1.capacity()); // Capacity is 70
    }
}
