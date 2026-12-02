package multithreading.runnable;

public class UseRunnable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Thread t1 = new Thread(new MyRunnable(), "Task 1");
		Thread t2 = new Thread(new MyRunnable(), "Task 2");
		
		t1.start();
		t2.start();
	}

}
