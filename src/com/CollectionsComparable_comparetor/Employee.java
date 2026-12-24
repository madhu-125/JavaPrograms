package com.CollectionsComparable_comparetor;

public class Employee implements Comparable<Employee> {

	private int eid;
	private String name;
	private double sal;

	public Employee(int eid, String name, double sal) {
		this.eid = eid;
		this.name = name;
		this.sal = sal;

	}

	public String toString() {
		return " [ eid = " + eid + " name = " + name + " sal = " + sal + "]";
	}

	@Override
	public int compareTo(Employee o) {
		if (this.sal > o.sal) {
			return 1;
		} else if (this.sal < o.sal) {
			return -1;
		} else {
			return 0;
		}
	};

}
