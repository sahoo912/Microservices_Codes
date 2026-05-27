package com.example.publisher.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
 
import com.example.publisher.dto.OrderEvent;
 
@Service
public class KafkaProducerService {
 
    @Autowired
    private KafkaTemplate<String, OrderEvent> kafkaTemplate;
 
    public void sendOrder(OrderEvent order) {
 
        // ✅ KEY = orderId → ensures same partition
        kafkaTemplate.send("orders-topic", order.getOrderId(), order);
 
        System.out.println("✅ Sent JSON: " + order);
    }
}
