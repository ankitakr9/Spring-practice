package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class OrderService {
	@Autowired
	public OrderService(EmailService service) {
		super();
		this.service = service;
	}
	private EmailService service;
	public void placeOrder() {
		System.out.println("Order placed");
		service.sendEmail();
	}
}
