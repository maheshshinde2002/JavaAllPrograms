package Multithreading;

public class createNewThread extends Thread {
    // Custom thread class.
        // Override the run method in Runnable.
        public void run()
        {
            System.out.println("New thread running ");
        }
        public static void main(String[] args)
        {
            System.out.println("Main thread running");

            // Create an object of MyThread class.
            createNewThread th = new createNewThread();

            // Now run thread on the object. For this, call start() method using reference variable t.
            th.start(); // This thread will execute statements inside run() method of MyThread object.
        }
    }

