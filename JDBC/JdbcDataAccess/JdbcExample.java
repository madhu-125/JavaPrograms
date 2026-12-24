package JdbcDataAccess;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import Jdbc.Model.StudentData;
import Jdbc.Utility.DbConnection;

public class JdbcExample {

	public void insert(StudentData s) {

		try {
			Connection con = DbConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("insert into StudentData values(?,?,?,?)");
			ps.setInt(1, s.getStid());
			ps.setString(2, s.getName());
			ps.setInt(3, s.getMarks());
			ps.setLong(4, s.getMoblie());

			int n = ps.executeUpdate();
			if (n > 0) {
				System.out.println(n + " row's inserted");
			} else {
				System.out.println("Something went wrong");
			}

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void selectData() {

		try {
			Connection con = DbConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("select * from studentData");

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				System.out.println(rs.getInt(1) + " : " + rs.getString(2) + "  :" + rs.getInt(3));
				System.out.println("----------------------");
			}

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void storeprocedure() {

		try {
			Connection con = DbConnection.getConnection();
			CallableStatement cs = con.prepareCall("{call new_procedure(?)}");

			cs.registerOutParameter(1, java.sql.Types.INTEGER);
			cs.execute();
			int n = cs.getInt(1);
			System.out.println(n);

		} catch (Exception e) {
			System.out.println(e);
		}
	}

}
