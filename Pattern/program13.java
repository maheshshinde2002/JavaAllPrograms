package Pattern;

public class program13 {
    public static void main(String[] args) {
        for (int i = 1; i <= 3; i++) {
            int num = 1;

            for (int j = 1; j <= i; j++) {
                System.out.print(num+" ");
                num++;
            }
            System.out.println();
        }
    }
}
