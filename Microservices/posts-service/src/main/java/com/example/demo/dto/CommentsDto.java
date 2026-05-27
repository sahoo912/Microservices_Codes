package com.example.demo.dto;

public class CommentsDto {

    private Long commentId;
    private String comment;
    private String commenter;
    private Long postId;

    public CommentsDto() {}

    public CommentsDto(long i, String comment, String commenter, long j) {
        this.commentId = i;
        this.comment = comment;
        this.commenter = commenter;
        this.postId = j;
    }

    public Long getCommentId() { return commentId; }
    public void setCommentId(Long commentId) { this.commentId = commentId; }

    public Long getPostId() { return postId; }
    public void setPostId(Long postId) { this.postId = postId; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public String getCommenter() { return commenter; }
    public void setCommenter(String commenter) { this.commenter = commenter; }
}