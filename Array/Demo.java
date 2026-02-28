package Array;

public class Demo {


public static void main(String [] args){
   int []arr={1,2,4,5,6};

//
//    for(int i=arr.length-1;i>=0;i--){
//        System.out.println(arr[i] +" ");
//
//    }}

    int i=0;
    int j= arr.length-1;

    while(i<j){
        int temp =arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        i++;
        j--;
    }
    for (int m=0;m<=arr.length-1;m++){
        System.out.println(arr[m]);
    }
    }

}
