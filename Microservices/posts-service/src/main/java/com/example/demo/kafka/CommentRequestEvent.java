package com.example.demo.kafka;

public class CommentRequestEvent {
    private Long postId;

    public Long getPostId() {
        return postId;
    }
    public void setPostId(Long postId) {
        this.postId = postId;
    }
}

