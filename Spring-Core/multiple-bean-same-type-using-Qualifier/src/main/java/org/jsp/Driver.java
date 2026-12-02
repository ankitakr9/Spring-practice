package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext ac= new AnnotationConfigApplicationContext(Config.class);
		ac.getBean("paymentService",PaymentService.class).placeOrder();
		
	}
}