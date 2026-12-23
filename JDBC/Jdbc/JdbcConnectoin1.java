package Jdbc;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;

public class JdbcConnectoin1 {

	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.jdbc.Driver");

			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/madhu");

			Statement st = con.createStatement();

			int n = st.executeUpdate("insert into student values(1,'Madhu',95)");

			if (n > 0) {
				System.out.println(n + "rows inserted ");
			} else {
				System.out.println("somethink went wrong");
			}
			con.close();

		} catch (Exception e) {
			e.printStackTrace();

		}

	}

}
