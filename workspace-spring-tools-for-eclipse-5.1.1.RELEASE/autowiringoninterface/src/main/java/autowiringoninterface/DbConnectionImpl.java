package autowiringoninterface;

import org.springframework.stereotype.Component;

@Component
public class DbConnectionImpl implements DbConnection {
 
	@Override
	public String getDriver() {
		// TODO Auto-generated method stub
		return "Type1 driver is laoded";
	}
 
	@Override
	public String getDatabase() {
		// TODO Auto-generated method stub
		return "MySql Database is used";
	}
 
}
