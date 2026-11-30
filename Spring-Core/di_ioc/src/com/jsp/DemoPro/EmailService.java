package com.jsp.DemoPro;


public class EmailService implements Notifier{
	@Override
	public void sendNotification() {
		System.out.println("order confirmation email sent");
	}
	
	
//	public void sendEmail() {
//		System.out.println("order confirmation email sent");
//	}
}
