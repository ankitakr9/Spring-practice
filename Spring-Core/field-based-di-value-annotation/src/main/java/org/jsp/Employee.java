package org.jsp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Employee {
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public double getSalary() {
		return salary;
	}
	
	@Value("101")
	private int id;
	@Value("Ankita")
	private String name;
	@Value("99000")
	private double salary;
	
}
