package javaannotations.testing;

import java.io.ObjectInputFilter.Config;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;


import javaannotations.config.Configu;
import javaannotations.pojo.Book;
import javaannotations.pojo.Order;
import javaannotations.pojo.Product;
 
public class Test {
	
	public static void main(String[] args) {
		
		AnnotationConfigApplicationContext context =
				new AnnotationConfigApplicationContext(Config.class);
		
		Book book =(Book) context.getBean(Book.class);
		System.out.println(book);
		
		
		Order order = (Order) context.getBean(Order.class);
		System.out.println(order);
		
		Product p = (Product) context.getBean(Product.class);
		System.out.println(p);
		context.close();
 
	}
 
}