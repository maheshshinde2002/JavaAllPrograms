package StringPrograms;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class countMaxOccuredCharInString {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println(" Enter the string :");
        String str = br.readLine();
        boolean[] visited = new boolean[str.length()];
        int maxCount = 0;
        char maxChar = ' ';
        for (int i = 0; i < str.length(); i++) {
            if (visited[i]) {
                continue;
            }
            int count = 1;
            for (int j = i + 1; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j)) {
                    visited[j] = true;
                    count++;
                }
            }
            if (count > 1) {
                System.out.println("diplicate element is : " + str.charAt(i) + " occured : " + count);

            }
            if (count > maxCount) {
                maxCount = count;
                maxChar = str.charAt(i);
            }
        }

            System.out.println("\nMaximum occurred character is: " + maxChar + " with count: " + maxCount);
        }
    }
