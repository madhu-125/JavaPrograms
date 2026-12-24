package com.CollectionsComparable_comparetor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MobileTest {
	public static void main(String[] args) {

		Mobile m1 = new Mobile(1, "Reno10 5G", "Oppo", 33000);
		Mobile m2 = new Mobile(2, "Galaxy S24", "Samsung", 65000);
		Mobile m3 = new Mobile(3, "iPhone 15", "Apple", 70000);
		Mobile m4 = new Mobile(4, "Redmi Note 13", "Xiaomi", 18000);
		Mobile m5 = new Mobile(5, "OnePlus 12", "OnePlus", 60000);
		Mobile m6 = new Mobile(6, "V29 5G", "Vivo", 29000);
		Mobile m7 = new Mobile(7, "Pixel 8", "Google", 55000);
		Mobile m8 = new Mobile(8, "GT 6", "Realme", 35000);
		Mobile m9 = new Mobile(9, "Edge 50", "Motorola", 25000);
		Mobile m10 = new Mobile(10, "Poco X6", "Poco", 21000);

		List<Mobile> lm = new ArrayList<>();

		lm.add(m1);
		lm.add(m2);
		lm.add(m3);
		lm.add(m4);
		lm.add(m5);
		lm.add(m6);
		lm.add(m7);
		lm.add(m8);
		lm.add(m9);
		lm.add(m10);

		Collections.sort(lm);

		for (Mobile m : lm)
			System.out.println(m);
	}
}