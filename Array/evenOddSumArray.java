package Array;

public class evenOddSumArray {
    public static void main(String[] args) {
        int evenSum=0;
        int oddSum=0;
        int []arr = {2,34,5,7,9,5,4,2};
        for (int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                evenSum=evenSum+arr[i];
            }
            else {
                oddSum=oddSum+arr[i];
            }

        }
        System.out.println( "sum of even : "+evenSum);
        System.out.println("sum of odd : "+oddSum);
    }
}
