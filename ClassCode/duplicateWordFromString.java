package ClassCode;
import java.io.*;
public class duplicateWordFromString {
    public static void main(String[] args)throws IOException {
        BufferedReader br =new BufferedReader(new InputStreamReader(System.in));
        System.out.println(" Enter the string : ");
        String str= br.readLine();
        String word = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch != ' ') {
                word += ch;
            } else {
                if (!word.equals("")) {
                    System.out.println(word);
                    word = "";
                }
            }
        }}}

