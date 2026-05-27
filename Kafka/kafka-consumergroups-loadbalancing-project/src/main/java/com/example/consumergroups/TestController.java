package com.example.consumergroups;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
 
@RestController
@RequestMapping("/kafka")
public class TestController {
 
    @Autowired
    private MessageProducer producer;
 
    @GetMapping("/send")
    public String send() {
        producer.sendMessages();
        return "✅ Messages sent";
    }
}
