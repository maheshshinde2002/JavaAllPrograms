package StringPrograms;
import java.io.*;
public class printSubtringFromString {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println(" Enter the string : ");
        String str = br.readLine();
//        for (int i = 0; i < str.length(); i++) {
//            for (int j = i + 1; j <= str.length(); j++) {
//                System.out.println(str.substring(i, j));
//
//            }
//        }
         char []ch =str.toCharArray();

        for (int i = 0; i < ch.length; i++) {
            String temp = "";
            for (int j = i; j < ch.length; j++) {
                temp += ch[j]; // build the substring manually
                System.out.println(temp);
            }
        }




    }
}