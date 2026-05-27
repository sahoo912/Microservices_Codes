package com.cts.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;

import com.cts.example.model.Book;
import com.cts.model1.Student;

@SpringBootApplication
@ComponentScan(basePackages = "com.cts")
public class SpringbootdemoApplication {

	public static void main(String[] args) {
		
		ApplicationContext context = SpringApplication.run(SpringbootdemoApplication.class, args);
		
		Book book = context.getBean(Book.class);
		System.out.println(book);
		Student st1 = context.getBean(Student.class);
		System.out.println(st1);
	}

}
