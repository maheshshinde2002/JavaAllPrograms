package ClassCode;

public class ShiftArrayLeft {
    public static void main(String[] args) {

        int arr[]={2,3,4,5,7,8};
        int k=2;
        int n=arr.length;
        int result[]=new int[n];
        for(int i=0;i<n;i++){
            result[i]=arr[(i+k)%n];
        }

        for(int i=0;i<n;i++){
            System.out.print(result[i]+" ");
        }
    }
}
