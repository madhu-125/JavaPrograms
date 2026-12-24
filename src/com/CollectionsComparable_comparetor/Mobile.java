package com.CollectionsComparable_comparetor;

public class Mobile implements Comparable<Mobile> {

	int id;
	String name;
	String brand;
	int price;

	Mobile(int id, String name, String brand, int price) {
		this.id = id;
		this.name = name;
		this.brand = brand;
		this.price = price;
	}

	public String toString() {
		return "id : " + id + " name : " + name + " brand : " + brand + " price : " + price;
	}

	/// String compare method
	@Override
	public int compareTo(Mobile o) {

//		String Ascending order.
//		return this.name.compareTo(o.name);

//		String Descending order. 
		return o.brand.compareTo(this.brand);
	}

	/// Here Integer values compare method

/**	@Override
	public int compareTo(Mobile o) {
		if (this.price > o.price) {
			return -1;
		} else if (this.price < o.price) {
			return 1;
		} else {
			return 0;
		}
**/	}

	/// Here Integer values compare method
	/*
	 * @Override public int compareTo(Mobile o) {
	 * 
	 * // Ascending order purpose return this.price - o.price; // descending order
	 * purpose / return Integer.compare(o.price, this.price); } 
	 */
	 
