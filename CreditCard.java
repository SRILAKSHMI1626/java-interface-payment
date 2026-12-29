package com.Interface;

public class CreditCard implements Payment {
	@Override
    public void pay(double amount){
	  double discount=amount*0.02;
	  double finalAmount=amount-discount;
	  System.out.println("CreditCard paument");
	  System.out.println("original amount:"+amount);
	  System.out.println("discount:"+discount);
	  System.out.println("FinalAmount:"+finalAmount);
	  
  }

}
