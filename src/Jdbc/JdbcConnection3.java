package Jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class JdbcConnection3 {

	public static void main(String[] args) {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/madhu", "root", "root");

			PreparedStatement ps = con.prepareStatement("insert into student values(?,?,?)");

			ps.setInt(1, 6);
			ps.setString(2, "Yashwanth");
			ps.setInt(3, 100);

			int n = ps.executeUpdate();
			if (n > 0) {
				System.out.println(n + " row's inserted");
			} else {
				System.out.println("something went wrong");
			}

			System.out.println("--------------------");
			
			String sql = "select * from student";

			ResultSet rs = ps.executeQuery(sql);

			while (rs.next()) {
				System.out.println(rs.getInt(1));
				System.out.println(rs.getString(2));
				System.out.println(rs.getInt(3));
				System.out.println();
				System.out.println("--------------------");
			}

			con.close();
			ps.close();
			rs.close();

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
