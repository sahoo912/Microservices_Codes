package springcorelearning.configuration;



import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import springcorelearning.modelpojo.Book;
import springcorelearning.modelpojo.Employee;

@Configuration
public class ModelConfig {
	
	@Bean("bk1")
	public Book createBook() {
		return new Book(1234,"Harry potter","JK Rwoling");
	}
	
	@Bean("bk2")
	public Book createBook2() {
		return new Book(1231,"Harry potter-2","JK Rwoling");
	}
	
	@Bean("emp1")
	public Employee createEmployee() {
		return new Employee(1289,"Himanshu","Chennai");
	}
	
}
