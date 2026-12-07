package com.Inheritance;

class Employee implements Cloneable {
	int id;
	String name;
	Address address;

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}

	public Employee(int id, String name, Address address) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
	}

}

class Address {
	String city;

	public Address(String city) {
		super();
		this.city = city;
	}

}

public class ShallowCopy {

	public static void main(String[] args) throws CloneNotSupportedException {
		Address a = new Address("Kurnool");
		Employee e1 = new Employee(1, "madhu", a);

		System.out.println(e1.id);
		System.out.println(e1.name);
		System.out.println(e1.address.city);
		System.out.println("===================");

		Employee e2 = (Employee) e1.clone();

		System.out.println(e2.id);
		System.out.println(e2.name);
		System.out.println(e2.address.city);
		System.out.println("===================");

		e2.id = 2;
		e2.name = "MadhuSudhan";
		e2.address.city = "Hyderabad";
		
		System.out.println(e2.id);
		System.out.println(e2.name);
		System.out.println(e2.address.city);
		System.out.println("===================");
		
		System.out.println(e1.id);
		System.out.println(e1.name);
		System.out.println(e1.address.city);
		System.out.println("===================");
	}
}