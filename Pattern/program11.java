package Pattern;

public class program11 {
    public static void main(String[] args) {
        int  n=3;
        for (int i=1;i<=3;i++){
            n-=2;
            for (int j=1;j<=3;j++){
                System.out.print(n +" ");
                n+=2;
            }
            System.out.println();
        }
    }
}
