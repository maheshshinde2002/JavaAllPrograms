package Multithreading;

public class YieldMethod extends Thread {
    public void run(){
        for (int i=1;i<=5;i++){
            System.out.println(Thread.currentThread()+" " +i);
        }
    }

    public static void main(String[] args) {
        YieldMethod y = new YieldMethod();
        y.start();
        Thread.yield();
        for (int i=1;i<=5;i++){
            System.out.println(Thread.currentThread().getName()+" " +i);
        }
    }
}
