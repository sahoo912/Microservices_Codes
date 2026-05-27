package com.example.paymentservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class PaymentKafkaServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(PaymentKafkaServiceApplication.class, args);
	}

}
