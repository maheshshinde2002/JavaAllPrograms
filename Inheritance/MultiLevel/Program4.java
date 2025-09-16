package Inheritance.MultiLevel;

class iPhone6 {
    void makeCalls(){
        System.out.println("Calling functionality.......");
    }
}

class iPhone10 extends iPhone6{

    void unlockPhoneByFaceId(){
        System.out.println("Unlocking phone by face Id.......");
    }

}
class iPhone12 extends iPhone10{

    void supportFor5GNetwork(){
        System.out.println("5G network support.......");
    }

}
public class Program4{
    public static void main(String[] args) {
        iPhone12 iPhone = new iPhone12();
        iPhone.makeCalls();
        iPhone.unlockPhoneByFaceId();
        iPhone.supportFor5GNetwork();
    }
}
