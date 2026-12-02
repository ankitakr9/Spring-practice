package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {

    @Autowired
    @Qualifier("razorPay")
    private PaymentGateway pg;

    void placeOrder() {
        pg.pay();
        System.out.println("Order placed");
    }
}
