package Array;
import java.io.*;
public class frequencyCheck {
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
                System.out.print(arr[i] +" ");
            }
        }
    }


