package ClassCode;

public class ArmstrongNo {
    public static void main(String[] args) {


        int n = 153;
        int sum=0;
       int temp=n;
       while(n!=0){
           int rem=n%10;
           sum=sum+(rem*rem*rem);
           n=n/10;
       }
       if (sum==temp){
           System.out.println("yes");
       }else {
           System.out.println("no");
       }
    }
}

/*🔹 What is an Armstrong Number?
An Armstrong number (for 3 digits) is a number such that:
sum of cube of its digits = the number itself
Example: 153
        1³ + 5³ + 3³
        = 1 + 125 + 27
        = 153 ✅
So, 153 is an Armstrong number.*/