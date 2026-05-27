package springcorelearning.implementation;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import springcorelearning.configuration.ModelConfig;
import springcorelearning.modelpojo.Book;

public class Implementation {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = 
				new AnnotationConfigApplicationContext(ModelConfig.class);
		
		Book b1 =  context.getBean("bk2",Book.class);
		System.out.println(b1);
		context.close();
	}

}
