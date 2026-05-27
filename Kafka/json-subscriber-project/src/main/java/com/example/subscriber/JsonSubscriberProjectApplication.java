package com.example.subscriber;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class JsonSubscriberProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(JsonSubscriberProjectApplication.class, args);
	}

}
