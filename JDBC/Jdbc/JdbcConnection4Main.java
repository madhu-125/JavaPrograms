package Jdbc;

import java.util.Scanner;

public class JdbcConnection4Main {

	public static void main(String[] args) {

		JdbcConnection4 jdbc = new JdbcConnection4();

		// jdbc.insert();
		Scanner sc = new Scanner(System.in);
		System.out.println("enter value");
		boolean flag = sc.nextBoolean();
		if (flag == true) {
			
			
			
			jdbc.selectData();

		}

	}

}
