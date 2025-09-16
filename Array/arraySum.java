package Array;
import java.io.*;
public class arraySum {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader( new InputStreamReader(System.in));
        System.out.println("enter the array size : ");
        int size = Integer.parseInt(br.readLine());
        int [] arr =new int [size];
        int sum=0;
        System.out.println("enter array element : ");
        for (int i=0;i<size;i++){
            arr[i]=Integer.parseInt(br.readLine());
        }
        System.out.println("array elements are : ");
        for(int i=0;i<size;i++){
            sum=sum+arr[i];
        }
        System.out.println(sum);
    }
}
