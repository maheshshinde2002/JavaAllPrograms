package StringPrograms;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class LargestCharacterInString {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println(" enter the string : ");
        String input = br.readLine();

        char maxChar = input.charAt(0); // initialize with first character

        for (int i = 1; i < input.length(); i++) {
            if (input.charAt(i) > maxChar) {
                maxChar = input.charAt(i);
            }
        }

        System.out.println("Largest character in the string is: " + maxChar);
    }
}
