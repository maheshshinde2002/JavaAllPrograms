package ClassCode;

public class ArmstrongNo1to100 {
    public static void main(String[] args) {

        for (int i = 0; i <= 1000;i++) {
            int temp = i;
            int sum = 0;
            int rem = 0;
            while (temp != 0) {
                rem = temp % 10;
                sum = sum + (rem * rem * rem);
                temp = temp / 10;
            }
            if (sum == i) {
                System.out.println(i + " ");
            }
        }
    }
}