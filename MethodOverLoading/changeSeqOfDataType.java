package MethodOverLoading;

public class changeSeqOfDataType {
    void multiply(int a, double b)
    {
        double m1 = a * b;
        System.out.println("Multiplication of two numbers: " +m1);
    }
    void multiply(double a, int b)
    {
        double m2 = a * b;
        System.out.println("Multiplication of two numbers: " +m2);
    }
    public static void main(String[] args)
    {
        changeSeqOfDataType m = new changeSeqOfDataType();
        m.multiply(10, 20.5); // Calls multiply() to calculate the multiplication of two arguments int and double.
        m.multiply(10.5, 30); // Calls multiply() to calculate the multiplication of two arguments double and int.
    }
}

