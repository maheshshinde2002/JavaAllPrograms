package StringPrograms;

import java.io.*;

public class reverseString {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println(" enter the string : ");
        String str = br.readLine();
        char [] ch = str.toCharArray();
        String rev=" ";
        for (int i=ch.length-1;i>=0;i--){
            System.out.print(ch[i]);
        }
    }
}
