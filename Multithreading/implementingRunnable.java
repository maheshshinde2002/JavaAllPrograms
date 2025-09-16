package Multithreading;

class xyz implements Runnable{
    public void run() {
        for (int i=1;i<=5;i++){
            System.out.println(i);
        }
    }
}
public class implementingRunnable {
    public static void main(String[] args) {
        xyz th=new xyz();
        Thread th1=new Thread(th);
        th1.start();
    }
}
