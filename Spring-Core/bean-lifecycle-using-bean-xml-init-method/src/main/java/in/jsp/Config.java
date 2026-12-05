package in.jsp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@ComponentScan
@Configuration
public class Config {
	@Bean(initMethod="initializeDb")
	public DBService dbService() {
		return new DBService();
	}
}
