package Jdbc;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class JdbcConnection4 {

	public void insert() {

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/madhu", "root", "root");

			PreparedStatement ps = con.prepareStatement("insert into student values(?,?,?)");
			ps.setInt(1, 8);
			ps.setString(2, "Naveen");
			ps.setInt(3, 100);

			int n = ps.executeUpdate();

			if (n > 0) {
				System.out.println(n + "row's inserted");
			} else {
				System.out.println("something went wrong");
			}

			con.close();
			ps.close();

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void selectData() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/madhu", "root", "root");

			PreparedStatement ps = con.prepareStatement("select * from student");

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				System.out.println("| " + rs.getInt(1) + " | " + rs.getString(2) + "  |" + rs.getInt(3) + " |");
				System.out.println("----------------------");
			}

		} catch (Exception e) {
			System.out.println(e);
		}
	}

}