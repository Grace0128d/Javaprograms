package javaprograms;

public class MyRunnableTask implements Runnable {
	
	public void run() {
		for(int i=1; i<5;i++) {
			System.out.println("thread running" + i);
			try {
				Thread.sleep(2000);	
			}catch (InterruptedException e) {
				// TODE Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
public static void main (String[] args) {
	MyRunnableTask task = new MyRunnableTask();
	Thread t1 = new Thread(task);
	t1.start();
  }
}
