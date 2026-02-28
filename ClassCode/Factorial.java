package ClassCode;

import com.mysql.cj.xdevapi.DeleteStatement;

public class Factorial {

    public static void main(String[] args) {

        System.out.println(facto(10));


    }
    static int facto(int num) {
        if (num < 0) {
            throw new IllegalArgumentException("Negative number not allowed");
        }
        if (num == 0 || num == 1) {
            return 1;
        }
        return num * facto(num - 1);
    }

}





    /*
   int n=5;
   int facto=1;
   for(int i=1;i<=n;i++){
        facto=facto*i;
   }
        System.out.println(facto);*/