package com.Abstract;

public abstract class Payment {

	abstract void makepayment();

	abstract void display();

}

class UpiPayment extends Payment {

	@Override
	void makepayment() {
		System.out.println(" own payment Upipayment");

	}

	@Override
	void display() {
		System.out.println("Display own payment Upipayment");
		System.out.println("-------------------------------------");

	}

}

class CreditCardPayment extends Payment {

	@Override
	void makepayment() {
		System.out.println(" own payment Creditcardpayment");
	}

	@Override
	void display() {
		System.out.println("Display own payment Creditcardpayment");
		System.out.println("-------------------------------------");

	}

}

class NetBankingPayment extends Payment {

	@Override
	void makepayment() {
		System.out.println(" own payment NetBankingPayment");
	}

	@Override
	void display() {
		System.out.println("Display own payment NetBankingPayment");
		System.out.println("-------------------------------------");

	}

	public static void main(String[] args) {
		Payment p = new NetBankingPayment();

		p.makepayment();
		p.display();

		Payment p1 = new UpiPayment();
		p1.makepayment();
		p1.display();

		Payment p2 = new CreditCardPayment();

		p2.makepayment();
		p2.display();
	}

}