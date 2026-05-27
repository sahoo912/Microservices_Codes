package com.example.demo.kafka;

import java.util.List;

import com.example.demo.dto.CommentsDto;

public class CommentResponseEvent {
    private Long postId;
    private List<CommentsDto> comments;

    public Long getPostId() { return postId; }
    public void setPostId(Long postId) { this.postId = postId; }

    public List<CommentsDto> getComments() { return comments; }
    public void setComments(List<CommentsDto> comments) { this.comments = comments; }
}
