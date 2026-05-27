package com.example.streams;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafkaStreams;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication

@EnableKafkaStreams   // ✅ ADD THIS
@EnableScheduling
public class SpringKafkaProjectApplication {
 
	public static void main(String[] args) {
		SpringApplication.run(SpringKafkaProjectApplication.class, args);
	}
 
}
