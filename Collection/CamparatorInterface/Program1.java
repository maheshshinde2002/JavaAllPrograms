package Collection.CamparatorInterface;

import java.util.*;

class Demo implements Comparator<Integer>{

    @Override
    public int compare(Integer o1, Integer o2) {
        if(o1%100>o2%100){
            return 1;
        }
        else {
            return -1;
        }
    }
}
public class Program1 {
    public static void main(String[] args) {
        List<Integer> al = new ArrayList<>();
        al.add(324);
        al.add(235);
        al.add(789);
        al.add(677);
        al.add(980);


        // 1️. Comparator using separate class
        Comparator<Integer> classComparator = new Demo();
        Collections.sort(al, classComparator);
        System.out.println("Sorted using Comparator class (last 2 digits): " + al);



        // Reset list for next sorting
        al = Arrays.asList(324, 235, 789, 677, 980);

        // 2️. Comparator using Anonymous Class
        Comparator<Integer> anonymousComparator = new Comparator<Integer>() {
            @Override
            public int compare(Integer o1,Integer o2) {
                if (o1 % 100 > o2 % 100) {
                    return 1;
                } else {
                    return -1;
                }
            }
        };

        Collections.sort(al, anonymousComparator);
        System.out.println("Sorted using Anonymous class (last 2 digits): " + al);

        // Reset list for next sorting
        al = Arrays.asList(324, 235, 789, 677, 980);


        // 3️⃣ Comparator using Lambda Expression
        Comparator<Integer> lambdaComparator = (o1, o2) -> (o1 % 10 > o2 % 10) ? 1 : -1;
        Collections.sort(al, lambdaComparator);
        System.out.println("Sorted using Lambda expression (last digit): " + al);

        // 4️⃣ Comparator using Direct Lambda (inline)
        al = new ArrayList<>(Arrays.asList(324, 235, 789, 677, 980));
        Collections.sort(al, (o1, o2) -> (o1 % 10 > o2 % 10) ? 1 : -1);
        System.out.println("Sorted using Direct Lambda in Collections.sort (last digit): " + al);




//        Comparator<Integer> no = (o1, o2) -> {
//            return o1%10>o2%10?1:-1;
//            }
//            ;
//            //in above code for same logic we have used the lambda expression
//            Collections.sort(al, (o1, o2) -> {
//                return o1%10>o2%10?1:-1;
//            };
//
//            for (int i : al) {
//                System.out.println(i);
//            }
        }
    }
