package com.example.demo.kafka;

public class CommentRequestEvent {
	public CommentRequestEvent() {
		
	}

    private Long postId;   // ✅ CHANGE Integer → Long

    public Long getPostId() {
        return postId;
    }

    public void setPostId(Long postId) {
        this.postId = postId;
    }
}
