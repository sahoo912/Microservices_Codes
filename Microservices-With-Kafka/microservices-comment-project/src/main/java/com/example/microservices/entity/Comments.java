package com.example.microservices.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "comments")
public class Comments {

    @Id
    @Column(name = "cid") // Matches your DB column 'cid'
    private int commentid;

    @Column(name = "comment")
    private String comment;

    @Column(name = "commenter")
    private String commenter;

    @Column(name = "pid") 
    private Long postId; // Use Long to match your other event classes

    // Ensure the Getter and Setter use exactly this casing
    public Long getPostId() { return postId; }
    public void setPostId(Long postId) { this.postId = postId; }

    public Comments() {}

    public Comments(Integer commentid, String commenter, String comment, Integer postid) {
        this.commentid = commentid;
        this.commenter = commenter;
        this.comment = comment;
        this.postId = postId;
    }

    // Getters and Setters
    public Integer getCommentid() { return commentid; }
    public void setCommentid(Integer commentid) { this.commentid = commentid; }
    public String getCommenter() { return commenter; }
    public void setCommenter(String commenter) { this.commenter = commenter; }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

}