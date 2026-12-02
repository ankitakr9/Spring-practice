package com.jsp.DemoPro;

public class Driver {
	public static void main(String[] args) {
		
		EmailService emailService =new EmailService();
		SmsService service=new SmsService();
		
		
		OrderService orderService=new OrderService(emailService);
		orderService.placeOrder();//example1
		
		OrderService orderService1=new OrderService(service);
		orderService1.placeOrder();//example1
		
	}
}
