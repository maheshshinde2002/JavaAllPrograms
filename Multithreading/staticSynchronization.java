package Multithreading;

class Table4 {
    public static synchronized void display(int n){
        for (int i=1;i<=10;i++){
            System.out.println(n*i);
        }
    }
}
class Thread5 extends Thread{

    public void run() {
        Table4.display(5);
    }
}
class Thread6 extends Thread{
    public void run() {
        Table4.display(6);
    }
}
public class staticSynchronization {
    public static void main(String[] args) {
        Thread5 th1=new Thread5();
        Thread6 th2=new Thread6();
        th1.start();
        th2.start();
    }
}









