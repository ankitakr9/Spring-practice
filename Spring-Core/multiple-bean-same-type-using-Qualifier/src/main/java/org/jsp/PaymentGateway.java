package org.jsp;

import org.springframework.stereotype.Component;

public interface PaymentGateway {
	void pay();
		
	
}
@Component
class RazorPay implements PaymentGateway{
	public void pay() {
		 
			System.out.println("using razopay");
		
	}
}
@Component
class Stripe implements PaymentGateway{
	public void pay() {
		 
		System.out.println("using stripe");
	
}
}
