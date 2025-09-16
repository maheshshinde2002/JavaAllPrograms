package ClassCode;

public class evenOddAddArray {
    public static void main(String[] args) {
        int [] arr={2,4,3,2,1};
        int evenSum=0;
        int oddSum=0;
        for (int i=0;i<arr.length;i++){
            if(i%2==0){
                evenSum=evenSum+arr[i];
            }
            else {
                oddSum=oddSum+arr[i];
            }
        }
        System.out.println(" even no sum is :  " +evenSum);
        System.out.println("odd no sum is : " +oddSum);
    }
}
