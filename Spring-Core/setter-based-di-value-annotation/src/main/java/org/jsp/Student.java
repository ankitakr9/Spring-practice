package org.jsp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
	public int getId() {
		return id;
	}
	@Value("101") //value based injection using setter method
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	@Value("Ankita")
	public void setName(String name) {
		this.name = name;
	}
	private int id;
	private String name;
	
}
