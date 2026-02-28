package ClassCode2;

public class SubArraySumIsGivenNo {
    public static void main(String[] args) {

        int []arr={12,5,31,9,21,8};
        int n=arr.length;
        int []subArray=new int [n];

        int num=45;
        for (int i=0;i<=n;i++){
            for(int j=i+1;j<n;j++){
                for(int k=j+1;k<n;k++){
                    if(arr[i]+arr[j]+arr[k]==num){
                        System.out.println(arr[i]+" "+arr[j]+" "+arr[k]);

                    }
                }
            }
        }

        }
    }

