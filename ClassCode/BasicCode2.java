package ClassCode;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BasicCode2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int positiveCount = 0, negativeCount = 0, zeroCount = 0;
        System.out.print("How many numbers do you want to enter? ");
        int count = Integer.parseInt(br.readLine());
        for (int i = 1; i <= count; i++) {
            System.out.print("Enter number " + i + ": ");
            int num = Integer.parseInt(br.readLine());
            if (num > 0) {
                positiveCount++;
            } else if (num < 0) {
                negativeCount++;
            } else {
                zeroCount++;
            }
        }
        System.out.println("positive no count is : " + positiveCount);
        System.out.println("negative no count is : " + negativeCount);
        System.out.println("zeros count is : " + zeroCount);

        }
    }


//19. Write a program to enter the numbers till the user wants and at the end it should display the count of positive, negative and zeros entered
//20. Write a program to enter the numbers till the user wants and at the end the program should display the largest and smallest numbers entered
//21. Write a program to find number and sum of all integer between 100 and 200 which are divisible by 9
//22. Write a program to convert a binary number into a decimal number without using array, function and while loop
//23. Write a program to check whether a number is a Strong Number or not
//24. Write a program to convert Hexadecimal to Decimal number system
//25. Write a Program to convert Hexadecimal to Octal number system
//26. Write a program to convert Hexadecimal to Binary number system
//27. Write a program to convert Decimal to Hexadecimal number system
//28. Write a program to convert Decimal to Octal number system
//29. Write a program to convert Decimal to Binary number system
//30. Write a Program to convert Binary to Octal number system
