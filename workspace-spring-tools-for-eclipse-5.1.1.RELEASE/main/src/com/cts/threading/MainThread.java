package com.cts.threading;


public class MainThread extends Thread {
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
	public static void main(String[] args) throws InterruptedException {
		MainThread t1 = new MainThread();//as it extends Thread class so it can use all it's functionality
		t1.start();//start will search for run
		t1.join();//t2 will not interrupt
		
		MainThread t2 = new MainThread();
		t2.start();
	}

}
