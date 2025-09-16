package StringPrograms;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class countCharInString2 {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println(" enter the string : ");
        String str = br.readLine();
        int count=1;
        for(int i=0;i<=str.length()-1;i++) {
            if (str.charAt(i) != ' ')
                count++;
        }
        System.out.println(count);
    }
}
