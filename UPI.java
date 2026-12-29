package com.Interface;

public class UPI implements Payment{
	@Override
	public void pay(double amount) {
	System.out.println("---UPI Payment----");
	System.out.println("Original amount: "+amount);
	System.out.println("No Discount Applied");
	System.out.println("FinalAmount:"+amount);
	}

}
