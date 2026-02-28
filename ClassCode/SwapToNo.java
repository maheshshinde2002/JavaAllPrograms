package ClassCode;

public class SwapToNo {

    public static void main(String[] args) {
        int a=10;
        int b=30;

        a=a+b;
        b=a-b;
        a=a-b;


        System.out.println("Value of a :"+a);
        System.out.println("value of b : "+b);
    }
}
