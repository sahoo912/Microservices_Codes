package autowiringoninterface;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
 
@Service
public class DbService {
	
	@Autowired
	//@Qualifier("oracle")
	DbConnection dbs;
	
	public String getDriverName() {
		return dbs.getDriver();
	}
	
	public String getDatabaseName() {
		return dbs.getDatabase();
	}
 
}
