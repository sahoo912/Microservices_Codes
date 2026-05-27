package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Main class for Eureka Server.
 * Enables service registry for microservices.
 */
@SpringBootApplication
@EnableEurekaServer
public class EurekaServer1Application {

    /**
     * Starts the Eureka Server application.
     */
    public static void main(String[] args) {
        SpringApplication.run(EurekaServer1Application.class, args);
    }
}