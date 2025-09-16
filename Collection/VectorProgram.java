package Collection;
import java.util.Vector;
public class VectorProgram {
    public static void main(String[] args) {
       Vector v =new Vector();
       v.add("java");
       v.add("xyz");
       v.add("hfg");
       v.add(6);
       v.add(4);
     v.add(2,"hi");


        System.out.println(v);
        System.out.println(v.capacity());
    }
}

/*
from JDK 1.0
public class Vector<E>
        extends java.util.AbstractList<E>
        implements java.util.List<E>,
        java.util.RandomAccess,
        Cloneable,
        java.io.Serializable

 */
