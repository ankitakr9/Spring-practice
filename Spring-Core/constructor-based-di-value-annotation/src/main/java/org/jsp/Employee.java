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
	public Employee(@Value("101") int id, @Value("Ankita") String name,@Value("99000") double salary) {
		
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	private int id;
	private String name;
	private double salary;
	
}
