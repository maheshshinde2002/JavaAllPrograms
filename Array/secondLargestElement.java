package Array;
public class secondLargestElement {
    public static void main(String[] args) {
        int [] arr ={9,9};
        int temp;
        for (int i=0;i<arr.length;i++){
                for(int j=i+1;j<arr.length;j++){
                    if(arr[i]>arr[j]){
                        temp=arr[i];
                        arr[i]=arr[j];
                        arr[j]=temp;
                    }
                }
            }
        int max = arr[arr.length - 1];
        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] != max) {
                System.out.println("Second largest element is: " + arr[i]);
                break;
            }
        }
    }
}
