package ClassCode;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class PrimeNo {

    public static void main(String[] args) throws IOException {

        BufferedReader br =new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter a No : ");
        int n=Integer.parseInt(br.readLine());
        int count = 0;
        for (int i = 2; i <=n;i++){
            boolean isPrime=true;
            for (int j=2;j<i;j++){
                if(i%j==0){
                    isPrime=false;
                    break;

                }
            }
        if(isPrime){
            System.out.print(i + " ");
            count++;
        }
        }
        System.out.println("  \ncount : "+count );
    }
}
