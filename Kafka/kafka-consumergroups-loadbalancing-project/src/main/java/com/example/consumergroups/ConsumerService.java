package com.example.consumergroups;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
 
@Service
public class ConsumerService {
 
    @KafkaListener(topics = "load-balance-topic", groupId = "load-balance-group")
    public void consume(ConsumerRecord<String, String> record) {
 
        System.out.println(
            "Thread: " + Thread.currentThread().getName()
            + " | Message: " + record.value()
            + " | Partition: " + record.partition()
        );
    }
}
