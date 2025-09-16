package Pattern;

public class program19 {
    public static void main(String[] args) {
        int row=3;
        int n=1;
        for(int i=1; i<=row ;i++){

            for(int j=i ; j<row ; j++){
                System.out.print("     ");
            }
            for(int k=1 ; k<=i ; k++){
                System.out.print(n+"   ");
                n+=row;
            }
            System.out.println();
        }
    }
}
