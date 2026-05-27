package com.cts.threading;
//way - 2 of creating threads
public class ThreadRunnable  implements Runnable {

	@Override
	public void run() {
		for(int i = 0 ; i<5 ; i++) {
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("Thread "+i);
		}
	}
	public static void main(String[] args) {
		ThreadRunnable run1 = new ThreadRunnable();
		Thread thread1 = new Thread(run1);
		thread1.start();
		
		ThreadRunnable run2 = new ThreadRunnable();
		Thread thread2 = new Thread(run1);
		thread2.start();
		

	}


}
