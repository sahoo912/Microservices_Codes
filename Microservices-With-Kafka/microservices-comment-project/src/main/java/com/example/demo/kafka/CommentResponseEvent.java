package com.example.demo.kafka;
import com.example.microservices.entity.Comments;
import java.util.List;

public class CommentResponseEvent {
	public CommentResponseEvent() {
		
	}
    private Long postId;
    private List<Comments> comments;

    public Long getPostId() { return postId; }
    public void setPostId(Long postId) { this.postId = postId; }

    public List<Comments> getComments() { return comments; }
    public void setComments(List<Comments> comments) { this.comments = comments; }
}
