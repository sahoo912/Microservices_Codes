package com.example.consumergroups;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
 
@Service
public class MessageProducer {
 
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;
 
    public void sendMessages() {
 
        for (int i = 11; i <= 60; i++) {
        	String key = "key-" + (i % 3); // distribute across partitions
        	kafkaTemplate.send("load-balance-topic", key, "msg-" + i);
            System.out.println("✅ Sent: msg-" + i);
        }
    }
}