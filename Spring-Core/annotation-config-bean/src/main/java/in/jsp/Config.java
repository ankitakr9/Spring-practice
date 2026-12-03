package in.jsp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Config {
//	@Bean("myBean")
//	public Demo demo() {
//		return new Demo();
//	}
	
	//or
	@Bean(value="myBean")
	public Demo demo() {
		return new Demo();
	}
}
