package Pattern;

public class program18 {
    public static void main(String[] args) {

        int row = 4;
        for(int i=1 ; i<=row ;i++){
            int n=1;

            for(int j=i ; j<row ;j++){
                System.out.print(" ");
            }
            for(int k=1 ; k<=i ; k++){
                System.out.print(n);
                n++;
            }

            System.out.println();
        }
    }
}
