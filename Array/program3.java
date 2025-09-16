package Array;
import java.io.*;
public class program3 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader( new InputStreamReader(System.in));
        System.out.println("enter the array size : ");
        int size = Integer.parseInt(br.readLine());
        int [] arr =new int [size];

        System.out.println("enter array element : ");
        for (int i=0;i<size;i++){
            arr[i]=Integer.parseInt(br.readLine());
        }
        System.out.println("array elements are : ");
        for(int i=0;i<size;i++){
            if(arr[i]%2==0){
                System.out.println("even no : " +arr[i] +" ");
            }
           else {
                System.out.println(" odd no " +arr[i]+ " ");
            }

        }
    }
}
