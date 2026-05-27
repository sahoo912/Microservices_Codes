package springbasiccore.main;

import java.awt.print.Book;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import springbasiccore.model.Employee;

public class Tester {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
		
		Book book = context.getBean(Book.class);// using class name 
		//or
		//Book book = (Book) context.getBean("book");//using id 
		// or using both
		//Book book = context.getBean("book",Book.class);
		
		Employee emp = context.getBean(Employee.class);//not recommended if class of multiple beans 
		System.out.println(emp);
	}

}
