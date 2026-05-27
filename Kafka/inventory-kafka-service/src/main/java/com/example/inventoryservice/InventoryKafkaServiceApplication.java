package com.example.inventoryservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class InventoryKafkaServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryKafkaServiceApplication.class, args);
	}

}
