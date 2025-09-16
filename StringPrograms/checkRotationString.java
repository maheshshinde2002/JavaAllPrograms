package StringPrograms;

public class checkRotationString {
    public static void main(String[] args) {
        String s1="abcd";
        String s2="cdba";
        if(s1.length()!=s2.length()){
            System.out.println("Not rotation of each other . ");
            return;
        }
        String s3=s1+s2;

    }
}
