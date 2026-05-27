package com.example.aop;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
 
@SpringBootApplication
public class SpringAopDemoApplication implements CommandLineRunner{
	
	@Autowired
	BussinessLogic bl;
 
	public static void main(String[] args) {
		SpringApplication.run(SpringAopDemoApplication.class, args);
	}
 
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		
		
		try {
			//bl.placeOrder();
			
		//	bl.placeShipment();
		//	bl.payment();
				
			bl.getAddress();
			
			}
			catch(Exception e) {
				
			}
		
		
	}
 
}
