package Multithreading;

public class DaemonThread  extends  Thread{
    public  void run(){
        System.out.println(Thread.currentThread().isDaemon());
        System.out.println("child thread");
    }

    public static void main(String[] args) {
        System.out.println("main thread");
        DaemonThread d= new DaemonThread();
        Thread t=new Thread(d);
        t.setDaemon(true);
        t.start();
    }
}
