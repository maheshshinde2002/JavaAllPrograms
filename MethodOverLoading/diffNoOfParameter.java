package MethodOverLoading;

public class diffNoOfParameter {
    void sum(int a,int b){
        int s = a + b;
        System.out.println("Sum of two numbers: " +s);
    }
    void sum(int a, int b, int c)
    {
        int t = a + b + c;
        System.out.println("Sum of three numbers: " +t);
    }
    public static void main(String[] args)
    {
        diffNoOfParameter a = new diffNoOfParameter();
        a.sum(10, 20); // This will call sum() method to calculate sum of two arguments.
        a.sum(50, 100, 20);
}}
