package com.example.demo.kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class CommentRequestProducer {

    @Autowired
    private KafkaTemplate<String, CommentRequestEvent> kafkaTemplate;

    public void requestComments(Long postId) {
        CommentRequestEvent event = new CommentRequestEvent();
        event.setPostId(postId);

        kafkaTemplate.send("comment-request-topic",
                postId.toString(), event);
    }
}
