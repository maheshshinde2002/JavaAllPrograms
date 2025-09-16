package StringPrograms;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class removeCharFromString {
    public static void main(String[] args) throws IOException {
        BufferedReader br =new BufferedReader(new InputStreamReader(System.in));
        System.out.println(" enetr the string : ");
        String str= br.readLine();
        System.out.println("enter char to remove : ");
        char str1= br.readLine().charAt(0);
        String result= "";
        for (int i=0;i<str.length();i++){
            if(str.charAt(i)!=str1){
                result=result+str.charAt(i);
            }
        }
        System.out.println(result);


    }
}
