package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Posts {
	
	@Id
	@Column(name = "post_id")
	private Integer postid;
	private String author;
	private String title;
	private String description;
	
	
	public Posts() {
		
	}


	public Posts(Integer postId, String author, String title, String description) {
		super();
		this.postid = postId;
		this.author = author;
		this.title = title;
		this.description = description;
	}


	public Integer getPostId() {
		return postid;
	}


	public void setPostId(Integer postId) {
		this.postid = postId;
	}


	public String getAuthor() {
		return author;
	}


	public void setAuthor(String author) {
		this.author = author;
	}


	public String getTitle() {
		return title;
	}


	public void setTitle(String title) {
		this.title = title;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}
	
	

}
