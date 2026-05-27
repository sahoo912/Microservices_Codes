package com.example.publisher.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
 
import com.example.publisher.dto.OrderEvent;
import com.example.publisher.service.KafkaProducerService;
 
@RestController
@RequestMapping("/orders")
public class OrderController {
 
    @Autowired
    private KafkaProducerService producer;
 
    @PostMapping
    public String createOrder(@RequestBody OrderEvent order) {
 
        producer.sendOrder(order);
 
        return "✅ Order sent to Kafka";
    }
}
