package Collection;

import java.util.TreeMap;

public class TreeMapFromMap {
    public static void main(String[] args) {
        TreeMap t= new TreeMap<>();
        t.put(30,"a");
        t.put(40,"b");
        t.put(20,"y");
        t.put(50,"d");
        t.put(80,"e");
        System.out.println(t.ceilingEntry(60));
        System.out.println(t);
//        System.out.println(t.floorEntry());
    }
}
