package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
	public OrderService(PaymentService ps) {
		super();
		this.ps = ps;
	}


	@Autowired  //optional @Autowired here
	private PaymentService ps;
	
	
	void placeOrder() {
		ps.pay();
		System.out.println("Order placed");
	}
}
