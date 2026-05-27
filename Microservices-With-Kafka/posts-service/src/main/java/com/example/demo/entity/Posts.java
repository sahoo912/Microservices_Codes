package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Posts {
	
	@Id
	private Integer postId;
	private String author;
	private String title;
	private String description;
	
	
	public Posts() {
		super();
	}


	public Posts(Integer postId, String author, String title, String description) {
		super();
		this.postId = postId;
		this.author = author;
		this.title = title;
		this.description = description;
	}


	public Integer getPostId() {
		return postId;
	}


	public void setPostId(Integer postId) {
		this.postId = postId;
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
