package Multithreading;

class Mythread extends Thread {
        public void run(){
            Thread th1=Thread.currentThread();
            String name=th1.getName();
        for(int i=0;i<=5;i++){
         System.out.println(i +" " +name);
         try {
             Thread.sleep(100);
         }
         catch (InterruptedException e){
             System.out.println(e);
         }
     }}
}
public class sleepMethod{
    public static void main(String[] args) {
        Mythread th = new Mythread();
        th.start();
        Thread th1 = Thread.currentThread();
        String name = th1.getName();
        for (int i = 0; i <= 5; i++) {
            System.out.println(i + " " + name);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }


}}