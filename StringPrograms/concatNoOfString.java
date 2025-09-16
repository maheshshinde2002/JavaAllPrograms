package StringPrograms;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class concatNoOfString {
    public static void main(String[] args) throws IOException {
        BufferedReader br =new BufferedReader(new InputStreamReader(System.in));
        System.out.println(" enter string to concatinet");
        String str= br.readLine();
        String str1=br.readLine();
        System.out.println(str+str1);
    }
}
