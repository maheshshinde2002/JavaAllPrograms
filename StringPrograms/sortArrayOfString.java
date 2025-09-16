package StringPrograms;
import java.io.*;
public class sortArrayOfString {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println(" enter the string : ");
        String str = br.readLine();
        char [] ch=str.toCharArray();
        char max=0;
        for(int i=0;i<ch.length;i++){
            for(int j=i+1 ;j<ch.length;j++){
                if(ch[i]>ch[j]){
                 max=ch[i];
                 ch[i]=ch[j];
                 ch[j]=max;
                }
            }
        }
        for (int i = 0; i < ch.length; i++) {
            System.out.print(ch[i]);
        }
    }
}
