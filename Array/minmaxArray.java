package Array;

import java.io.*;

public class minmaxArray {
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
        int min = arr[0];
        int max = arr[0];

        // Loop through the array
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        // Output the results
        System.out.println("Minimum element in the array: " + min);
        System.out.println("Maximum element in the array: " + max);
    }
}
