package Array;

public class charArray {
    public static void main(String[] args) {
        char [] arr={'2','a','g','@','&'};
        for (int i=0;i<arr.length;i++){
            if((arr[i]>='A'&& arr[i]<='Z') || (arr[i]>='a'&& arr[i]<='z')){
                System.out.print(arr[i] +" ");
            }

        }
    }
}
