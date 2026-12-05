package in.jsp;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
@Component
public class DbConfig {
	@PostConstruct
	void initializeDB() {
		System.out.println("initialized DB");
	}
	@PreDestroy
	void releaseResource() {
		System.out.println("realising resource");
	}
}
