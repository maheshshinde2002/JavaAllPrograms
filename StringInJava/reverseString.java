package StringInJava;

public class reverseString {
    public static void main(String[] args) {
        String s=new String("madam");
        String rev="";
        char []c=s.toCharArray();
        for(int i=c.length-1;i>=0;i--){
            rev=rev+c[i];
        }
        System.out.println(rev);
        if(rev.equals(s)){
            System.out.println("pallindrome");
        }else {
            System.out.println("not pallindrome");
        }



        int rem,revv=0,num=4345;
        int newnum=num;
        while(num > 0)
        {
            rem = num % 10; // getting remainder.
            revv = (revv * 10) + rem;
            num = num / 10;
        }
        if(revv == newnum)
            System.out.println("Number is Palindrome");
        else
            System.out.println("Number is not Palindrome");
    }
}
