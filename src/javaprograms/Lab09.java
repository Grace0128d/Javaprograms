package javaprograms;

class MyThread1 extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread 1 - Count: " + i);
            try {
                Thread.sleep(500);  
            } catch (InterruptedException e) {
                System.out.println("Thread 1 Interrupted");
            }
        }
    }
}

class MyRunnable implements Runnable {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread 2 - Count: " + i);
            try {
                Thread.sleep(500);  
            } catch (InterruptedException e) {
                System.out.println("Thread 2 Interrupted");
            }
        }
    }
}

public class Lab09{
    public static void main(String[] args) {
 
        MyThread1 t1 = new MyThread1();

        
        MyRunnable myRunnable = new MyRunnable();
        Thread t2 = new Thread(myRunnable);

        
        t1.start();
        t2.start();

        System.out.println("Main thread finished starting both threads.");
    }
}

