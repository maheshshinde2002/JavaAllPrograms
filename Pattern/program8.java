package Pattern;

public class program8 {
    public static void main(String[] args) {
        int n=1;
        char ch='a';
        for(int i=1;i<=4;i++){
            for(int j=1;j<=4;j++){
                if(i%2==0){
                    System.out.print(ch+" ");
                    ch++;
                }
                else{
                    System.out.print(n+" ");
                    n++;

                }

            }
            System.out.println();
        }
    }
}
