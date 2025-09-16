package StringInJava;

public class StringClassConstructor {
    public static void main(String[] args) {
        String s= "hello";
        String s1= new String(s);

        String s2=new String();   //1
        System.out.println(s2.length());

        String s3= new String("hello");
        StringBuffer sb= new StringBuffer("hiii");
        String a=new String(sb);
        System.out.println(a);

        StringBuilder sb1=new StringBuilder();

        byte [] b= {104,103,97};
        String c=new String(b);
        System.out.println(c);

        char [] b1= {'a','d','c'};
        String c1=new String(b1);
        System.out.println(c1);

        char [] d= new char[]{'s','f','g'};
        String d2=new String("sfg");
        System.out.println(d);
        System.out.println(d2);



    }
}
