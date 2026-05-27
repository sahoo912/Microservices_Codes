package com.example.inventoryservice.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.inventoryservice.dto.OrderEvent;

@Service
public class InventoryConsumer {

    @KafkaListener(
            topics = "payment-topic",
            groupId = "inventory-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(OrderEvent order) {

        System.out.println("📦 Inventory Updated for: ");
        System.out.println(order);
               
    }
}

