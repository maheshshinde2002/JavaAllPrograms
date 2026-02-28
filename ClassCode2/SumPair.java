package ClassCode2;

public class SumPair {
    public static void main(String[] args) {
        int []arr={4,5,7,11,9,13,8,12};

        for (int i=0;i<arr.length-1;i++){
            for (int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==20){
                    System.out.println(arr[j]+" "+arr[i]);
                }
            }
        }

    }
}
