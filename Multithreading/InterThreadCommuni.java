package Multithreading;

class Demo extends  Thread{
    int total=0;
    public void run(){
        synchronized (this ){
            for(int i=1;i<=10;i++){
                total=total+100;
            }
            this.notify();
        }
    }
}
public class InterThreadCommuni extends Thread {
    public static void main(String[] args) throws InterruptedException {
       Demo d= new Demo();
       d.start();
        //System.out.println("total earning : "+d.total+" rs");
        synchronized (d){
            d.wait();
            System.out.println("total earning : "+d.total+" rs");
        }
    }

}
