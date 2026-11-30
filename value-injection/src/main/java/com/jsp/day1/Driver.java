package com.jsp.day1;
import org.springframework.beans.factory.BeanFactory;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
public static void main(String[] args) {
	BeanFactory bf= new ClassPathXmlApplicationContext("config.xml");
	System.out.println(bf);
	OrderService os=(OrderService)bf.getBean("order");
	System.out.println(os);
}
}
