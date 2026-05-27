package com.example.paymentservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.paymentservice.dto.OrderEvent;

@Service
public class PaymentConsumer {

    @Autowired
    private KafkaTemplate<String, OrderEvent> kafkaTemplate;

    @KafkaListener(
            topics = "order-topic",
            groupId = "payment-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(OrderEvent order) {

        System.out.println("💰 Processing Payment for: " +order.getOrderId());
       // System.out.println(order);
        
        kafkaTemplate.send(
                "payment-topic",
                order.getOrderId(),
                order
        );
        
    }
}
