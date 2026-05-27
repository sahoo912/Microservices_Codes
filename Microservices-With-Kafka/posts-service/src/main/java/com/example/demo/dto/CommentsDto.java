package com.example.demo.dto;


public class CommentsDto {

    private int commentId;
    private String comment;
    private String commenter;
    private int postId;
    

    public CommentsDto(int commentId, String comment, String commenter, int postId) {
		super();
		this.commentId = commentId;
		this.comment = comment;
		this.commenter = commenter;
		this.postId = postId;
	}
	public Integer getCommentId() { return commentId; }
    public void setCommentId(Integer commentId) { this.commentId = commentId; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public String getCommenter() { return commenter; }
    public void setCommenter(String commenter) { this.commenter = commenter; }

    public Integer getPostId() { return postId; }
    public void setPostId(Integer postId) { this.postId = postId; }
}
