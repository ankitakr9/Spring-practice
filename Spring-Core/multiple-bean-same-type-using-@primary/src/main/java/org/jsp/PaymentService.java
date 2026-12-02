package org.jsp;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

public interface PaymentService {
	void pay();
}
@Component
class UPI implements PaymentService{
	public void pay() {
		System.out.println("payment using upi");
	}
}
@Primary
@Component
class card implements PaymentService{
	public void pay() {
		System.out.println("payment using card");
	}
}
