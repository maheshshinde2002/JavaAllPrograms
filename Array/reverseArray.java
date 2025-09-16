package Array;
import java.io.*;

public class reverseArray {
    public static void main(String[] args)throws IOException {
        BufferedReader br =new BufferedReader(new InputStreamReader(System.in));
        System.out.print("enter size of array : ");
        int size = Integer.parseInt(br.readLine());
        int [] arr= new int [size];
        System.out.print(" enter array element :  ");
        for (int i=0;i<arr.length;i++){
            arr[i]=Integer.parseInt(br.readLine());
        }
        System.out.print("array element are : ");
        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i] +" ");
        }
        System.out.print(" Reveresd array is : ");
        for (int i=arr.length-1;i>=0;i--){
            System.out.print(arr[i] +" ");
        }
    }
}
