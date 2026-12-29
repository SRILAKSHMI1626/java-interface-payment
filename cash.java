package com.Interface;

public class cash implements Payment {
	@Override
	public void pay(double amount) {
	System.out.println("---Cash Payment----");
	System.out.println("Original amount: "+amount);
	System.out.println("No Discount Applied");
	System.out.println("FinalAmount:"+amount);
	}
	
	

}
