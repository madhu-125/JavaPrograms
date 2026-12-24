package com.CollectionsComparable_comparetor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class LaptopComparator {
	public static void main(String[] args) {

		Laptop lap1 = new Laptop(1, "SwiftGo14", "Acer", 54000, 2024);
		Laptop lap2 = new Laptop(2, "Inspiron15", "Dell", 62000, 2023);
		Laptop lap3 = new Laptop(3, "Pavilion15", "HP", 58000, 2024);
		Laptop lap4 = new Laptop(4, "ThinkPadE14", "Lenovo", 75000, 2024);
		Laptop lap5 = new Laptop(5, "MacBookAir", "Apple", 95000, 2024);
		Laptop lap6 = new Laptop(6, "Vivobook15", "Asus", 48000, 2023);
		Laptop lap7 = new Laptop(7, "GalaxyBook3", "Samsung", 68000, 2023);
		Laptop lap8 = new Laptop(8, "Aspire5", "Acer", 45000, 2022);
		Laptop lap9 = new Laptop(9, "Victus15", "HP", 72000, 2024);
		Laptop lap10 = new Laptop(10, "IdeaPadSlim5", "Lenovo", 60000, 2025);

		List<Laptop> list = new ArrayList<>();
		list.add(lap1);
		list.add(lap2);
		list.add(lap3);
		list.add(lap4);
		list.add(lap5);
		list.add(lap6);
		list.add(lap7);
		list.add(lap8);
		list.add(lap9);
		list.add(lap10);
		Comparator<Laptop> c = new Comparator<Laptop>() {

			public int compare(Laptop l1, Laptop l2) {
				return l2.name.compareTo(l1.name);

			}
		};

		Collections.sort(list, c);

		for (Laptop lt : list) {
			System.out.println(lt);
		}
	}

}
