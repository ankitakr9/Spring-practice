package in.jsp;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class DBService {
	@PostConstruct
	public void initializeDb() {
		System.out.println("Db initialized");
	}
}
