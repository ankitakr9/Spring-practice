package com.jsp.DemoPro;

public class OrderService {
	//private EmailService emailService = new EmailService();
	
	
	//private SmsService smsService = new SmsService();
	
	//private Notifier notifier =new SmsService();
	private Notifier notifier;
	
	public OrderService(Notifier notifier) {
		super();
		this.notifier = notifier;
	}

	public Notifier getNotifier() {
		return notifier;
	}

	public void setNotifier(Notifier notifier) {
		this.notifier = notifier;
	}

	public void placeOrder() {
		System.out.println("Order placed successfully");
		
		notifier.sendNotification();
	}
	
	
//	public void placeOrder() {
//		System.out.println("Order placed successfully");
//		//emailService.sendEmail();
//		smsService.sendSms();
//	}
}
