package com.example.demo.kafka;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.microservices.entity.Comments;
import com.example.microservices.repository.CommentRepository;

@Service
public class CommentRequestConsumer {

    @Autowired
    private CommentRepository repository;

    @Autowired
    private KafkaTemplate<String, CommentResponseEvent> kafkaTemplate;

    @KafkaListener(topics = "comment-request-topic", groupId = "group1")
    public void consume(CommentRequestEvent event) {

        //System.out.println("🔥🔥🔥 EVENT RECEIVED: " + event); // DEBUG

        System.out.println("🔥 Received POST ID: " + event.getPostId());

        List<Comments> comments = repository.findByPostId(event.getPostId());

        CommentResponseEvent response = new CommentResponseEvent();
        response.setPostId(event.getPostId());
        response.setComments(comments);

        kafkaTemplate.send("comment-response-topic", response);

        System.out.println("✅ Response sent for postId: " + event.getPostId());
    }

}