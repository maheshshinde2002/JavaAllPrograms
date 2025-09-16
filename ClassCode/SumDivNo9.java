package ClassCode;
//21. Write a program to find number and sum of all integer between 100 and 200 which are divisible by 9

public class SumDivNo9 {
    public static void main(String[] args) {
        int count=0;
        int sum=0;
        for (int i=100;i<=200;i++){
            if(i%9==0){
                count++;
                sum=sum+i;
            }
        }
        System.out.println("Count of no is : "+count);
        System.out.println("Sum of no which are divisible by 9 : "+sum);
    }
}
