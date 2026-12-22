package com.Collections.LinkedList;

import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class EmployeeTest {

	public static void main(String[] args) {

		Employee emp1 = new Employee(1, "Madhu", 48000.0);
		Employee emp2 = new Employee(2, "vishnu", 55000.0);
		Employee emp3 = new Employee(3, "madhuav", 50000.0);
		Employee emp4 = new Employee(4, "vishnupriya", 71000.0);
		Employee emp5 = new Employee(5, "madhuavi", 46000.0);

		List<Employee> list = new ArrayList<>();

		list.add(emp1);
		list.add(emp2);
		list.add(emp3);
		list.add(emp4);
		list.add(emp5);

//		System.out.println(list);
		
		Collections.sort(list);
		for (Employee e : list) {
			System.out.println(e);
		}
	}

}
