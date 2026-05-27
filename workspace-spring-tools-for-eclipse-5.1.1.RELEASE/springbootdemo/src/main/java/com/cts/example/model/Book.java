package com.cts.example.model;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Component
//@Getter
//@Setter
//@AllArgsConstructor
//@ToString
//@NoArgsConstructor
public class Book {
	int isbn;
	String name;
	String Author;
	
	public Book() {
		
	}
	public Book(int isbn, String name, String author) {
		super();
		this.isbn = isbn;
		this.name = name;
		Author = author;
	}
	public int getIsbn() {
		return isbn;
	}
	public void setIsbn(int isbn) {
		this.isbn = isbn;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAuthor() {
		return Author;
	}
	public void setAuthor(String author) {
		Author = author;
	}
	@Override
	public String toString() {
		return "Book [isbn=" + isbn + ", name=" + name + ", Author=" + Author + "]";
	}
	
}
