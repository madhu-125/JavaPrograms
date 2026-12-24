package com.CollectionsComparable_comparetor;

public class Laptop {
	int id;
	String name;
	String brand;
	int price;
	int year;

	public Laptop(int id, String name, String brand, int price, int year) {
		this.id = id;
		this.name = name;
		this.brand = brand;
		this.price = price;
		this.year = year;
	}

	public String toString() {
		return "id : " + id + " name : " + name + " Brand : " + brand + " price : " + price + " year : " + year;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String greName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}
}
