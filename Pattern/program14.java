package Pattern;

public class program14 {
    public static void main(String[] args) {
        for (int i=1;i<=3;i++){
            for (int j=1;j<=3-i+1;j++){
                System.out.print("*");

            }
            System.out.println();
        }
    }
}




//  for (int i = 3; i >= 1; i--) {         // Start from 3 stars, go down to 1
//        for (int j = 1; j <= i; j++) {
//        System.out.print("*");
//            }
//                    System.out.println();             // Move to next line after each row
//        }