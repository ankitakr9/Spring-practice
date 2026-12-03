package in.jsp.InjectingValueInList;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		BeanFactory bf= new ClassPathXmlApplicationContext("config.xml");
		Student s=(Student)bf.getBean("std");
		System.out.println(s.getName());
		System.out.println(s.getEmail());
		System.out.println(s.getSubject());
	}
}
