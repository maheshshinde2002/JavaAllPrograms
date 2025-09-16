package Collection.Cursors;
import java.util.Vector;
import java.util.Enumeration;
public class EnumerationTest {
    public static void main(String[] args) {
        Vector v = new Vector();

        for (int i=1;i<=10;i++)
        {
            v.addElement(i);
        }
        System.out.println(v);


// Creating an object of Enumeration by calling elements() method of vector class using reference variable v.
        Enumeration e = v.elements();
        while(e.hasMoreElements())
        {
            Integer i = (Integer)e.nextElement(); // Direct type casting in one step.
            System.out.println(i);
        }
    }

}
