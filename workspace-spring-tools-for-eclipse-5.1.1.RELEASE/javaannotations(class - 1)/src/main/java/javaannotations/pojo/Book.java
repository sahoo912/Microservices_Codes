package javaannotations.pojo;

import org.springframework.stereotype.Component;

@Component
public class Book {
	
	int isbn;
	String author;
	String name;
	
	public Book() {
		this.isbn=1234;
		this.author="John";
		this.name="DevOps";
	}
 
 
	public void setIsbn(int isbn) {
		this.isbn = isbn;
	}
 
 
	public void setAuthor(String author) {
		this.author = author;
	}
 
 
	public void setName(String name) {
		this.name = name;
	}
 
 
	public Book(int isbn, String author, String name) {
		super();
		this.isbn = isbn;
		this.author = author;
		this.name = name;
	}
 
 
	public int getIsbn() {
		return isbn;
	}
 
	
 
	
	public String getAuthor() {
		return author;
	}
 
	
 
	public String getName() {
		return name;
	}
 
	
	
	public void finalmethod() {
		System.out.println("executed at the time of destroy");
	}
	
	public void beginmethod() {
		System.out.println("Executed at the time of initialization");
	}
 
	@Override
	public String toString() {
		return "Book [isbn=" + isbn + ", author=" + author + ", name=" + name + "]";
	}
	
 
}