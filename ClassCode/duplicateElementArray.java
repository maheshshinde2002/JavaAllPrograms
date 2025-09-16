package ClassCode;
import java.io.*;
public class duplicateElementArray {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter size of array: ");
        int size = Integer.parseInt(br.readLine());
        int[] arr = new int[size];
        int [] temp=new int[size];
        System.out.println(" enter array element : ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }
        for (int i = 0; i < arr.length; i++) {
          for (int j=i+1;j<arr.length;j++){
              if(arr[i]==arr[j]){
                 temp[i]=arr[j];
                  System.out.println(temp[i] +" ");
                 }
            }
        }
        int max=temp[0];
        for(int i=0;i<temp.length;i++){
            if(temp[i]>max){
                max=temp[i];
            }
        }
        System.out.println(" maximun element in array is : " +max);
    }
}



//       int max=arr[0];
//       for (int i = 0; i < arr.length; i++) {
//        for (int j=i+1;j<arr.length;j++){
//        if(arr[i]==arr[j]){
//            if(max<arr[i]){
//            max=arr[i];
//        }
//        }