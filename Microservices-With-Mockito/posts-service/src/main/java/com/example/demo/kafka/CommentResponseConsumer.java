package com.example.demo.kafka;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CommentsDto;

@Service
public class CommentResponseConsumer {

    private Map<Long, List<CommentsDto>> responseMap = new ConcurrentHashMap<>();

    @KafkaListener(topics = "comment-response-topic", groupId = "post-group")
    public void consume(CommentResponseEvent event) {
        responseMap.put(event.getPostId(), event.getComments());
    }

    public List<CommentsDto> getComments(Long postId) {
        return responseMap.get(postId);
    }
}
