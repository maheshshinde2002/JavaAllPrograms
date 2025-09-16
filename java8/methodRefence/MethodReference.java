package java8;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.List;

public class MethodReference {
    public static void main(String[] args) {
        List<String>s=new ArrayList<>();
        s.add("2");
        s.add("4");
        s.add("6");
        s.add("1");
        s.add("8");
        s.add("3");
        //s.add("A");   // numberformatexception

        s.stream().map((String s1)->Integer.parseInt(s1)).forEach(e-> System.out.println("element are  " +e));     //lambda
        s.stream().map(Integer::parseInt).forEach(e-> System.out.println("element are  " +e));     //method expression

        List<String>m=new ArrayList<>();
        m.add("A");
        m.add("B");
        m.add("J");
        m.add("D");

        m.stream().map(e->e.toLowerCase()).forEach(d-> System.out.println(d));     //lambda
        m.stream().map(String::toLowerCase).forEach(d-> System.out.println(d));     //method reference


    }
}
