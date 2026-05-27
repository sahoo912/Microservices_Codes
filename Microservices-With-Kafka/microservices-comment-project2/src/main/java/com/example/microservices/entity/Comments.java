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

    @Column(name = "pid") // Matches your DB column 'pid'
    private int postid;

    public Comments() {}

    public Comments(Integer commentid, String commenter, String comment, Integer postid) {
        this.commentid = commentid;
        this.commenter = commenter;
        this.comment = comment;
        this.postid = postid;
    }

    // Getters and Setters
    public Integer getCommentid() { return commentid; }
    public void setCommentid(Integer commentid) { this.commentid = commentid; }
    public String getCommenter() { return commenter; }
    public void setCommenter(String commenter) { this.commenter = commenter; }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
    public Integer getPostid() { return postid; }
    public void setPostid(Integer postid) { this.postid = postid; }
}