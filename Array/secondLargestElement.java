package Array;
public class secondLargestElement {
    public static void main(String[] args) {
        int [] arr ={9,9,45,66,7,758};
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
        int max = arr.length - 1;
        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] != max) {
                System.out.println("Second largest element is: " + arr[i]);
                break;
            }
        }
    }
}

/*
     int []arr={1,2,3,3};
        int max=arr[0];
        int sMax=0;
        for(int i=0;i<=arr.length-1;i++){

        if (arr[i] > max) {
              sMax = max;
              max = arr[i];
        }
        else if (arr[i] > sMax && arr[i] != max) {
             sMax = arr[i];
        }
        }

        System.out.println("Second Max = " + sMax);
        System.out.println("Max = " + max);
        }
*/