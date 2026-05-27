package com.examples.postcrud.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="post")
public class Posts {

	
	@Id
	int postid;
	String author;
	String title;
	String description;
	
	public Posts() {
		
	}
	
	public Posts(int postid, String author, String title, String description) {
		super();
		this.postid = postid;
		this.author = author;
		this.title = title;
		this.description = description;
	}

	public int getPostid() {
		return postid;
	}

	public void setPostid(int postid) {
		this.postid = postid;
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

	@Override
	public String toString() {
		return "Posts [postid=" + postid + ", author=" + author + ", title=" + title + ", description=" + description
				+ "]";
	}
	
}
