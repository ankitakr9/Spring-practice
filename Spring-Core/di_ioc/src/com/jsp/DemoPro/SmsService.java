package com.jsp.DemoPro;

public class SmsService implements Notifier{
	
	
	@Override
	public void sendNotification() {
		System.out.println("order confirmation sms sent");
	}
	
//	void sendSms() {
//		System.out.println("order confirmation sms sent");
//	}
}
