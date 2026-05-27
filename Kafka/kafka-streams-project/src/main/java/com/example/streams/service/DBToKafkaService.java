package com.example.streams.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
 
import com.example.streams.model.OrderEvents;
import com.example.streams.repository.OrderEventRepository;
 
@Service
public class DBToKafkaService {
 
    @Autowired
    private OrderEventRepository repository;
 
    @Autowired
    private KafkaTemplate<String, OrderEvents> kafkaTemplate;
 
    @Scheduled(fixedRate = 5000) // every 5 seconds
    public void publishOrders() {
 
        List<OrderEvents> orders = repository.findAll();
 
        for (OrderEvents order : orders) {
 
            kafkaTemplate.send(
                "mysql-kafka-stream-topic",
                order.getOrderid(),
                order
            );
 
            System.out.println("✅ Sent to Kafka: " + order.getOrderid());
        }
    }
}