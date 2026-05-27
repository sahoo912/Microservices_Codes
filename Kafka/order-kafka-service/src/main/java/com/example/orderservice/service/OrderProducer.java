package com.example.orderservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.orderservice.dto.OrderEvent;



@Service
public class OrderProducer {
	
	 @Autowired
	    private KafkaTemplate<String, OrderEvent> kafkaTemplate;

	    public void sendOrder(OrderEvent order) {

	        kafkaTemplate.send("order-topic",
	                order.getOrderId(), order);

	        System.out.println("✅ Order Placed for Order Id:" + order.getOrderId());
	    }


}
