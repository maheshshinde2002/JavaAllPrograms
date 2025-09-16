package Array;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class armstrongaNoArray {
    public static void main(String[] args) throws IOException {
//        int n=153
//                ;
//        int sum=0,rem,rev;
//        int temp=n;
//        while(n!=0){
//            rev=n%10;
//            sum=sum+(rev*rev*rev);
//            n=n/10;
//        }
//        if(sum==temp){
//            System.out.println("yes");
//        }
//        else {
//            System.out.println(" no");
//        }


        BufferedReader br =new BufferedReader(new InputStreamReader(System.in));
        System.out.println("enter size of array : ");
        int size = Integer.parseInt(br.readLine());
        int [] arr= new int [size];
        System.out.println(" enter array element :  ");
        for (int i=0;i<arr.length;i++){
            arr[i]=Integer.parseInt(br.readLine());
        }

        for (int i=0;i<arr.length;i++) {

                int temp = arr[i];
                int sum=0,rev,rem;
                while (temp != 0) {
                    rev = temp % 10;
                    sum = sum + (rev*rev*rev);
                    temp = temp / 10;
                }
                if (arr[i] == sum) {
                    System.out.println("Armstrong no are : " + arr[i]);
                } else {
                    System.out.println("Not armstrong no : " + arr[i]);

            }
        }

    }

}
