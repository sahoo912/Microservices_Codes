package com.examples.security;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class SpringsSecurityJwtDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringsSecurityJwtDemoApplication.class, args);
	}

}
