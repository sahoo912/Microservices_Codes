package com.example.customer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.kafka.annotation.EnableKafka;

/**
 * Main class for Customer Service application. Enables Eureka discovery and
 * Kafka support.
 */

@SpringBootApplication
@EnableKafka
@EnableDiscoveryClient
public class CustomerManagement1Application {

	/**
	 * Starts the Spring Boot application.
	 */

	public static void main(String[] args) {
		SpringApplication.run(CustomerManagement1Application.class, args);
	}

}
