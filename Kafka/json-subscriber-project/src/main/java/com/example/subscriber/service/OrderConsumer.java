package com.example.subscriber.service;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
 
import com.example.subscriber.dto.OrderEvent;
 
@Service
public class OrderConsumer {
 
    @KafkaListener(
            topics = "orders-topic",
            groupId = "order-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(OrderEvent order) {
 
        System.out.println("📥 Received Order:");
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Product: " + order.getProduct());
        System.out.println("Amount: " + order.getAmount());
 
    }
}