package StringPrograms;

import java.io.*;

public class countVowelsInString {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println(" enter the string : ");
        String s = br.readLine();
        int count=0;
        char [] ch=s.toCharArray();
        for (int i=0;i<s.length();i++){
             if(s.charAt(i)=='a' || s.charAt(i)=='A' || s.charAt(i)=='e' || s.charAt(i)=='E'
                    || s.charAt(i)=='i' || s.charAt(i)=='I' || s.charAt(i)=='o' || s.charAt(i) == 'O'
                    || s.charAt(i)=='u' || s.charAt(i) == 'U'){
                 count++;
             }

            }
            System.out.println(count);
        }}


