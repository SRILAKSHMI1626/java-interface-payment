package com.Interface;

public class PaymentMain {

	public static void main(String[] args) {
		Payment p1=new CreditCard();
		Payment p2=new UPI();
		Payment p3=new cash();
		p1.pay(10000);
		p2.pay(20000);
		p3.pay(30000);
		
	}

}
