package Pattern;

public class program24 {
    public static void main(String[] args) {
        int rows = 3; // Total number of rows
int n=1;
        for (int i = 4; i >= 1; i--) {         // Start from 3 stars, go down to 1
        for (int j = 1; j <= i; j++) {
            if(n%2==0){
                System.out.print(n*n +" ");
                n++;
            }
            else {
                System.out.print(n+" ");
                n++;
            }

            }
                    System.out.println();             // Move to next line after each row
        }
    }
}
