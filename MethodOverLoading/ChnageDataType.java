package MethodOverLoading;

public class ChnageDataType {
        int sub( int x, int y)
        {
            int a = x - y;
            System.out.println("Subtraction of two numbers: " +a);
            return a;
        }
        double sub(double x, double y)
        {
            double b = x - y;
            System.out.println("Subtraction of two numbers: " +b);
            return b;
        }
        public static void main(String[] args)
        {
            ChnageDataType s = new ChnageDataType();
            s.sub(6, 5); // This will call sub() method to calculate the subtraction of two int type arguments.
            s.sub(20.8, 10.9); //This will call sub() method to calculate the subtraction of two double type arguments.
        }
}
