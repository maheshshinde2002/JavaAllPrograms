package ClassCode;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class minMaxCode {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter first number: ");
        int num = Integer.parseInt(br.readLine());

        int min = num;
        int max = num;
        String choice;

        do {
            System.out.print("Do you want to enter another number? (y/n): ");
            choice = br.readLine();

            if (choice.equalsIgnoreCase("y")) {
                System.out.print("Enter number: ");
                num = Integer.parseInt(br.readLine());

                if (num < min) {
                    min = num;
                }

                if (num > max) {
                    max = num;
                }
            }

        } while (choice.equalsIgnoreCase("y"));

        System.out.println("\nSmallest number entered: " + min);
        System.out.println("Largest number entered: " + max);
    }
}
