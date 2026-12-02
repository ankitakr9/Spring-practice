package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class OrderService {
	public EmailService getService() {
		return service;
	}
	@Autowired
	public void setService(EmailService service) {
		this.service = service;
	}

	private EmailService service;
	void PlaceOrder() {
		System.out.println("Order placed");
		service.sendEmail();
	}
}
