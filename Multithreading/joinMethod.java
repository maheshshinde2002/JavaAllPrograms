package Multithreading;

class MyThread2 extends Thread{
    public void run(){
//        try {
//            this.join();
//        }
//        catch (InterruptedException e){                         //deadlock condition
//            System.out.println(e);
//        }
         for (int i=1;i<=5;i++){
            System.out.println(i + " " +Thread.currentThread().getName() );
        }
    }
}
public class joinMethod {
    public static void main(String[] args) throws InterruptedException {
        MyThread2 th =new MyThread2();
        th.start();
        th.join();
        for (int i=1;i<=5;i++){
            System.out.println(i + " " +Thread.currentThread().getName() );
        }
    }
}
