package com.cts.java8;

public class AcacdemyMain {

	public static void main(String[] args) {
		Academy aca = new Academy() {//anonymous
			
			@Override
			public void getTraining() {
				System.out.println("Anonymous Inner ype of abstarct method");
			}
		};
		
		
		Academy.test();
		Academy.getInfo();
		aca.getTraining();
		
	}

}
