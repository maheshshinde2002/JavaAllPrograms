package Array;

public class checkSubsetOfArray {
    public static void main(String[] args) {
        int [] arr={10,50,40,90,80,20,40,60};
        int []arr1={10,20};
        boolean isSubset=true;
        for (int i=0;i<arr1.length;i++){
            boolean found = false;
            for (int j=0;j<arr.length;j++){
                if(arr[j]==arr1[i]){
                    found=true;
                    break;
                }
            }
            if(!found){
                isSubset=false;
                break;
            }

        }
        if(isSubset){
            System.out.println("Yes, it is a subset.");
        }
        else {
            System.out.println("No, it is not a subset.");
        }
    }
}
