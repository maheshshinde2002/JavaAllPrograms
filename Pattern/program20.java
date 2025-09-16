package Pattern;

public class program20 {
    public static void main(String[] args) {
        int row=5;
         for(int i=1;i<=row;i++){
            int  n=5;
             for (int j=i;j<row;j++){
                 System.out.print( " ");
             }
             for(int k=1;k<=i;k++){
                if(i%2==0){
                    System.out.print(n);
                    n++;
                }
                else {
                    System.out.print(n);
                    n--;
                }
             }
             System.out.println();
     }
    }
}
