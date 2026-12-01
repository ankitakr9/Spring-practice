package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class OrderService {
	@Autowired
	private EmailService service;
	public void placeOrder() {
		System.out.println("Order placed");
		service.sendEmail();
	}
}
