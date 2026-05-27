package autowiringoninterface;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class OracleImpl implements DbConnection {

	@Override
	public String getDriver() {
		// TODO Auto-generated method stub
		return "Type2 driver is loaded";
	}

	@Override
	public String getDatabase() {
		// TODO Auto-generated method stub
		return "Oracle database is used";
	}

}