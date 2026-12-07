package com.ExceptionHandle;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcConnection {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch78", "root", "root");

		Statement st = con.createStatement();

		String sql = "select * from emp";
		ResultSet rs = st.executeQuery(sql);

		while (rs.next()) {
			System.out.println(rs.getInt(1));
			System.out.println(rs.getString(2));
			System.out.println(rs.getDouble(3));
			System.out.println(rs.getInt(4));
			System.out.println();
			System.out.println("--------------------");
		}

		rs.close();
		con.close();
		st.close();

	}
}