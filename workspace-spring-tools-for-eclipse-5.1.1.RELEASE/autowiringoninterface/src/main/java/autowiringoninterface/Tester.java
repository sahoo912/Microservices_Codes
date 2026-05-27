package autowiringoninterface;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Tester {
	 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AnnotationConfigApplicationContext context =
				new AnnotationConfigApplicationContext(TestConfigurations.class);
		
		DbService service = context.getBean(DbService.class);
		System.out.println(service.getDriverName());
		System.out.println(service.getDatabaseName());
	}
 
}