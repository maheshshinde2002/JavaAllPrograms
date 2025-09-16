package Array;

public class arraySorting {
    public static void main(String[] args) {
        int [] arr = {12,34,21,35,7,3,4,5};
        int length=arr.length;
        int temp=0;
        for (int i=0;i<length;i++){
            for (int j=i+1;j<length;j++){
                if (arr[j]<arr[i]) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;

                }
            }
        }
        System.out.println();
        System.out.println("sorted array is : ");
        for (int i=0;i<length;i++){
            System.out.println(arr[i] +" ");
        }
    }
}
